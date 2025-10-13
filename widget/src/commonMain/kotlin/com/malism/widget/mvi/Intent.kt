package com.malism.widget.mvi

interface Intent

class InitIntent: Intent
class RefreshIntent(): Intent
class ReadIntent<T>(val data: T): Intent
class FavoriteIntent<T>(val data: T): Intent
class BrowseIntent<T>(val data: T): Intent
class AddIntent<T>(val data: T): Intent
class EditIntent<T>(val data: T): Intent
class UpdateIntent<T>(val data: T): Intent
class DeleteIntent<T>(val data: T): Intent
class QueryIntent<T>(val data: T): Intent
