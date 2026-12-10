package org.mtransit.commons

@Suppress("unused", "KotlinConstantConditions", "SimplifyBooleanWithConstants")
object FeatureFlags {
    // @formatter:off

    const val F_PRE_FILLED_DB = false
    // const val F_PRE_FILLED_DB = true // WIP

    // const val F_GENERATE_GTFS_STATIC_DB = false
    const val F_GENERATE_GTFS_STATIC_DB = true // WIP

    // const val F_USE_GTFS_STATIC_DB = false
    const val F_USE_GTFS_STATIC_DB = true // WIP

    const val F_TRANSITION = false
    // const val F_TRANSITION = true // WIP

    const val F_NAVIGATION = false
    // const val F_NAVIGATION = true // WIP

    // const val F_WORK_MANAGER_DB_DEPLOY = false
    const val F_WORK_MANAGER_DB_DEPLOY = true // WIP

    // const val F_PROVIDER_DEPLOY_SYNC_GTFS_ONLY = false
    const val F_PROVIDER_DEPLOY_SYNC_GTFS_ONLY = true // WIP

    const val F_MODULE_AUTO_OPEN = false
    // const val F_MODULE_AUTO_OPEN = true // WIP

    // const val F_USE_ROUTE_TYPE_FILTER = false
    // TODO @Deprecated("remove this flag", ReplaceWith("true"))
    const val F_USE_ROUTE_TYPE_FILTER = true // WIP

    // const val F_AVOID_DATA_CHANGED = false
    const val F_AVOID_DATA_CHANGED = true // WIP

    const val F_EXPORT_SERVICE_ID_INTS = false
    // const val F_EXPORT_SERVICE_ID_INTS = true // WIP // only marginal gains in APK size because of Android optimizations

    // const val F_EXPORT_FLATTEN_SERVICE_DATES = false
    const val F_EXPORT_FLATTEN_SERVICE_DATES = true // WIP

    const val F_EXPORT_STRINGS = false
    // const val F_EXPORT_STRINGS = true // WIP // only marginal gains in APK size because of Android optimizations

    // region Schedule

    // const val F_EXPORT_SCHEDULE_SORTED_BY_ROUTE_DIRECTION = false
    const val F_EXPORT_SCHEDULE_SORTED_BY_ROUTE_DIRECTION = true // WIP

    // const val F_EXPORT_SCHEDULE_STRINGS = false
    const val F_EXPORT_SCHEDULE_STRINGS = true // WIP

    // const val F_EXPORT_TRIP_ID_INTS = false
    const val F_EXPORT_TRIP_ID_INTS = true // WIP

    // const val F_EXPORT_TRIP_ID = false
    const val F_EXPORT_TRIP_ID = true // WIP

    // const val F_EXPORT_ARRIVAL_W_TRIP_ID = false
    const val F_EXPORT_ARRIVAL_W_TRIP_ID = F_EXPORT_TRIP_ID && true // WIP

    // const val F_SCHEDULE_NO_QUOTES = false
    const val F_SCHEDULE_NO_QUOTES = true // WIP

    // const val F_SCHEDULE_IN_MINUTES = false
    const val F_SCHEDULE_IN_MINUTES = true // WIP

    // const val F_EXPORT_STOP_SEQUENCE = false
    const val F_EXPORT_STOP_SEQUENCE = true

    // endregion Schedule

    // const val F_USE_TRIP_IS_FOR_SERVICE_UPDATES = false
    const val F_USE_TRIP_IS_FOR_SERVICE_UPDATES = true // WIP

    // const val F_EXPORT_DIRECTION_STOP_LAST = false
    const val F_EXPORT_DIRECTION_STOP_LAST = true

    const val F_EXPORT_STOP_TIMEZONE_ID = false
    // const val F_EXPORT_STOP_TIMEZONE_ID = true

    // @formatter:on
}
