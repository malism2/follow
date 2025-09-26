package com.malism.widget.mvi

interface StateChange

class LoadingState(): StateChange
class SuccessState<T>(val data: T): StateChange
class FailState<T>(val data: T): StateChange
