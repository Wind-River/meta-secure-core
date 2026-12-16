# do_get_public_keys exports the RPM public key from the GPG keyring. sign_rpm_ext imports
# the key only before do_package_write_rpm and do_rootfs, so this task can run before the key
# is in the keyring and export nothing. Import it here first.
do_get_public_keys[prefuncs] += "${@'check_rpm_public_key' if bb.data.inherits_class('sign_rpm_ext', d) else ''}"
do_get_public_keys[depends] += "${@'${GPG_DEP}' if bb.data.inherits_class('sign_rpm_ext', d) else ''}"
