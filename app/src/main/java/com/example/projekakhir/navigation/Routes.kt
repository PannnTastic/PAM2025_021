package com.example.projekakhir.navigation

sealed class Routes(val route: String) {

    //Auth
    object Splash : Routes("splash")
    object Login : Routes("login")
    object Register : Routes("register")

    //User
    object UserHome : Routes("user_home")
    object Events : Routes("events")
    object EventDetail : Routes("event_detail/{slug}"){
        fun createRoute(slug: String) = "event_detail/$slug"
    }
    object Merch : Routes("merch")
    object MerchDetail : Routes("merch_detail/{slug}"){
        fun createRoute(slug: String) = "merch_detail/$slug"
    }
    object Checkout : Routes("checkout/{type}/{slug}") {
        fun createRoute(type: String, slug: String) = "checkout/$type/$slug"
    }
    object MyTransactions : Routes("my_transactions")
    object Profile : Routes("profile")

    //Admin
    object AdminDashboard : Routes("admin_home")

    object ManageEvents : Routes("manage_events")
    object CreateEvents : Routes("create_event")
    object EditEvents : Routes("edit_event/{slug}"){
        fun createRoute(slug: String) = "edit_event/$slug"
    }

    object ManageMerch : Routes("manage_merch")
    object CreateMerch : Routes("create_merch")
    object EditMerch : Routes("edit_merch/{slug}"){
        fun createRoute(slug: String) = "edit_merch/$slug"
    }

    object ManageTransactions : Routes("manage_transactions")
    object TransactionDetail : Routes("transaction_detail/{id}"){
        fun createRoute(id: Int) = "transaction_detail/$id"
    }

    object ManageCategories : Routes("manage_categories")
    object CreateCategory : Routes("create_category")
    object EditCategory : Routes("edit_category/{slug}"){
        fun createRoute(slug: String) = "edit_category/$slug"
    }

}