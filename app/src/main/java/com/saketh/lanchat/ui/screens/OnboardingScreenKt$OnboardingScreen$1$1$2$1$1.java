package com.saketh.lanchat.ui.screens;

import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import com.saketh.lanchat.data.repository.LanChatRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: OnboardingScreen.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.saketh.lanchat.ui.screens.OnboardingScreenKt$OnboardingScreen$1$1$2$1$1", f = "OnboardingScreen.kt", i = {}, l = {ComposerKt.invocationKey, ComposerKt.compositionLocalMapKey, ComposerKt.providerValuesKey}, m = "invokeSuspend", n = {}, s = {})
final class OnboardingScreenKt$OnboardingScreen$1$1$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $displayName$delegate;
    final /* synthetic */ Function0<Unit> $onComplete;
    final /* synthetic */ LanChatRepository $repository;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OnboardingScreenKt$OnboardingScreen$1$1$2$1$1(LanChatRepository lanChatRepository, Function0<Unit> function0, MutableState<String> mutableState, Continuation<? super OnboardingScreenKt$OnboardingScreen$1$1$2$1$1> continuation) {
        super(2, continuation);
        this.$repository = lanChatRepository;
        this.$onComplete = function0;
        this.$displayName$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OnboardingScreenKt$OnboardingScreen$1$1$2$1$1(this.$repository, this.$onComplete, this.$displayName$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OnboardingScreenKt$OnboardingScreen$1$1$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0065 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0074 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (!StringsKt.isBlank(OnboardingScreenKt.OnboardingScreen$lambda$1(this.$displayName$delegate))) {
                    this.label = 1;
                    if (this.$repository.getUserPreferences().setDisplayName(StringsKt.trim((CharSequence) OnboardingScreenKt.OnboardingScreen$lambda$1(this.$displayName$delegate)).toString(), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                this.label = 2;
                if (this.$repository.getUserPreferences().setOnboardingCompleted(true, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.label = 3;
                if (this.$repository.initialize(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.$onComplete.invoke();
                return Unit.INSTANCE;
            case 1:
                ResultKt.throwOnFailure($result);
                this.label = 2;
                if (this.$repository.getUserPreferences().setOnboardingCompleted(true, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.label = 3;
                if (this.$repository.initialize(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.$onComplete.invoke();
                return Unit.INSTANCE;
            case 2:
                ResultKt.throwOnFailure($result);
                this.label = 3;
                if (this.$repository.initialize(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.$onComplete.invoke();
                return Unit.INSTANCE;
            case 3:
                ResultKt.throwOnFailure($result);
                this.$onComplete.invoke();
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
