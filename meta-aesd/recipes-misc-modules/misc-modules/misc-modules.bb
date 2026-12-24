# Recipe created by recipetool
# This is the basis of a recipe and may need further editing in order to be fully functional.
# (Feel free to remove these comments when editing.)

# Unable to find any files that looked like license statements. Check the accompanying
# documentation and source headers and set LICENSE and LIC_FILES_CHKSUM accordingly.
#
# NOTE: LICENSE is being set to "CLOSED" to allow you to at least start building - if
# this is not accurate with respect to the licensing of the software being built (it
# will not be in most cases) you must specify the correct value before using this
# recipe for anything other than initial testing/development!
LICENSE = "CLOSED"
LIC_FILES_CHKSUM = ""

# No information for SRC_URI yet (only an external source tree was specified)
SRC_URI = "git://github.com/teiamas/aeld-assignment-7.git;protocol=https;branch=main"
SRCREV = "0bd738101999a03de75589fa90cae02ad5a6d586"
PV = "1.0+git${SRCPV}"
S = "${WORKDIR}/git"

inherit module update-rc.d

INITSCRIPT_NAME = "S98lddmisc"
INITSCRIPT_PARAMS = "start 98 S . stop 0 0 6 ."

INHIBIT_PACKAGE_DEBUG_SPLIT = "1"

# Disable automatic kernel module package splitting
KERNEL_SPLIT_MODULES = "0"

PACKAGES = "${PN}"
FILES:${PN} = "${sysconfdir}/* /lib/*"

SRC_URI += "file://misc-modules-init"

do_compile() {
    make -C ${STAGING_KERNEL_DIR} M=${S}/misc-modules modules CFLAGS_MODULE=-I${S}/include
}

do_install() {
    make -C ${STAGING_KERNEL_DIR} M=${S}/misc-modules modules_install \
        DEPMOD=echo MODLIB=${D}/lib/modules/${KERNEL_VERSION}
    install -d ${D}${sysconfdir}/init.d
    install -m 0755 ${WORKDIR}/misc-modules-init ${D}${sysconfdir}/init.d/${INITSCRIPT_NAME}
}
