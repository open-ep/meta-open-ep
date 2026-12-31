# Opt-in: MACHINE_FEATURES:append = " pixpaper-drm"
# Included only when enabled, so that the layer leaves the kernel signature alone.
include ${@bb.utils.contains('MACHINE_FEATURES', 'pixpaper-drm', 'pixpaper-drm.inc', '', d)}
