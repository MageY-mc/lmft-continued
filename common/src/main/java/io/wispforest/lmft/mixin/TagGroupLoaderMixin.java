package io.wispforest.lmft.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import io.wispforest.lmft.LMFTCommon;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagLoader;
import net.minecraft.util.DependencySorter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.List;
import java.util.function.BiConsumer;

@Mixin(value = TagLoader.class, priority = 800)
public abstract class TagGroupLoaderMixin<T> {
    @WrapOperation(
        method = "tryBuildTag(Lnet/minecraft/tags/TagEntry$Lookup;Ljava/util/List;)Lcom/mojang/datafixers/util/Either;",
        at = @At(value = "INVOKE", target = "Ljava/util/List;isEmpty()Z")
    )
    private boolean preventTagsFromFailingToLoad(List<?> missingElements, Operation<Boolean> original) {
        LMFTCommon.handleAndLogInvalidEntries(missingElements);
        return original.call(missingElements);
    }

    @WrapOperation(
        method = "build",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/util/DependencySorter;orderByDependencies(Ljava/util/function/BiConsumer;)V"
        )
    )
    private void trackCurrentTagId(
        DependencySorter<Identifier, ?> instance,
        BiConsumer<Identifier, Object> consumer,
        Operation<Void> original
    ) {
        original.call(instance, (BiConsumer<Identifier, Object>) (id, contents) -> {
            LMFTCommon.setTagId(id);
            try {
                consumer.accept(id, contents);
            } finally {
                LMFTCommon.setTagId(null);
            }
        });
    }
}
