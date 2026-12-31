SUMMARY = "User-space demos for Open-EP PIXPAPER e-paper modules"
DESCRIPTION = "C programs that drive PIXPAPER e-paper panels from user space \
over spidev and libgpiod, packaged per board."
HOMEPAGE = "https://github.com/open-ep/linux-user-space-examples"
BUGTRACKER = "https://github.com/open-ep/linux-user-space-examples/issues"
SECTION = "graphics"
LICENSE = "GPL-3.0-only"
LIC_FILES_CHKSUM = "file://LICENSE;md5=db95b6e40dc7d26d8308b6b7375637b6"

DEPENDS = "libgpiod"

PV = "0.0+git"
SRCREV = "b63e959c82493816009239ae4409d8198e35556f"
SRC_URI = "git://github.com/open-ep/linux-user-space-examples.git;protocol=https;branch=master;destsuffix=${BP}"

S = "${UNPACKDIR}/${BP}"
B = "${WORKDIR}/build"

# Only sources that build against libgpiod 2.x. The others (FRDM-IMX93,
# i.MX8MP, TOPST D3-G, Raspberry Pi 2, Milk-V Duo 256M, and the 2.13" color
# demo for RK3588) still use the 1.x API upstream.
PIXPAPER_SRCS = " \
    2.13/color/spi/pixpaper-213-c-test-kakip.c \
    2.13/dual/spi/story/pixpaper-213-dual-test-kakip-story.c \
    2.13/mono/spi/pixpaper-213-m-robot-eye-kakip.c \
    2.13/mono/spi/pixpaper-213-m-test-rpi5.c \
    2.13/mono/spi/pet/pixpaper-213-m-test-rpi5-pet.c \
    2.13/mono/spi/video/pixpaper-213-m-test-rpi5-video.c \
    4.26/mono/spi/pixpaper-426-m-test-kakip.c \
    4.26/mono/spi/pixpaper-426-m-test-rk3588.c \
    4.26/mono/spi/video/pixpaper-426-m-test-kakip-video.c \
    4.26/mono/spi/video/pixpaper-426-m-test-rpi5-video.c \
"

# Upstream has no top-level build; the flags follow its ci/build-one.sh.
do_compile() {
    for src in ${PIXPAPER_SRCS}; do
        ${CC} ${CPPFLAGS} ${CFLAGS} -std=gnu11 \
            -Wno-error=incompatible-pointer-types \
            ${S}/$src -o ${B}/$(basename $src .c) ${LDFLAGS} -lgpiod -lm
    done
}

do_install() {
    install -d ${D}${bindir}
    for src in ${PIXPAPER_SRCS}; do
        install -m 0755 ${B}/$(basename $src .c) ${D}${bindir}/
    done
}

PACKAGE_BEFORE_PN = "${PN}-kakip ${PN}-rk3588 ${PN}-rpi5"

SUMMARY:${PN}-kakip = "${SUMMARY} (Kakip)"
SUMMARY:${PN}-rk3588 = "${SUMMARY} (RK3588)"
SUMMARY:${PN}-rpi5 = "${SUMMARY} (Raspberry Pi 5)"

FILES:${PN}-kakip = "${bindir}/*-kakip*"
FILES:${PN}-rk3588 = "${bindir}/*-rk3588*"
FILES:${PN}-rpi5 = "${bindir}/*-rpi5*"

# The main package only pulls in every board package.
ALLOW_EMPTY:${PN} = "1"
RDEPENDS:${PN} = "${PN}-kakip ${PN}-rk3588 ${PN}-rpi5"
