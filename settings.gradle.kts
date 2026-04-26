rootProject.name = "surge-server"

include("app")
include("common")

include("infra:orm")
include("infra:redis")
include("infra:translation")
include("infra:json")

include("modules:system")
