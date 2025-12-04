package ir.company.tvapp.navigation

sealed class Screens(val route: String) {

    object Home: Screens("home")

    object Movie: Screens("movie")


    fun routeWithArgs(vararg args: String) =
        buildString{
            append(route)
            args.forEachIndexed { index, string ->
                append("?$index={$index}")
            }
        }

    fun paramsWithArgs(vararg args: String) =
        buildString{
            append(route)
            args.forEachIndexed { index, string ->
                append("?$index=$string")
            }
        }

}