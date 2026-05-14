require recipes-core/images/core-image-base.bb

DESCRIPTION = "Custom Team Image for Raspberry Pi 5"

IMAGE_INSTALL += " \
    openssh \
    wpa-supplicant \
    htop \
"
