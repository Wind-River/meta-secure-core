DESCRIPTION = "EFI Secure Boot packages for secure-environment."

inherit packagegroup

SELOADER_PKG = "${@'seloader' if d.getVar('UEFI_SELOADER') == '1' else ''}"

pkgs = "\
    grub-efi \
    efitools \
    efibootmgr \
    mokutil \
    shim \
"

RDEPENDS:${PN}:x86 = "${pkgs}"
RDEPENDS:${PN}:x86-64 = "${pkgs} \
                         ${SELOADER_PKG} \
                        "

kmods = "\
    kernel-module-efivarfs \
    kernel-module-efivars \
"

RRECOMMENDS:${PN}:x86 += "${kmods}"
RRECOMMENDS:${PN}:x86-64 += "${kmods}"
