# meta-open-ep

Yocto Project / OpenEmbedded layer for
[Open-EP](https://www.open-ep.org) PIXPAPER e-paper modules.

The layer is listed in the
[OpenEmbedded Layer Index](https://layers.openembedded.org/layerindex/branch/master/layer/meta-open-ep/).

Adding the layer changes nothing in a build until you install a package or
enable a feature described below.

## Dependencies

| Layer | Repository |
| ----- | ---------- |
| openembedded-core (meta) | https://git.openembedded.org/openembedded-core |
| meta-oe | https://git.openembedded.org/meta-openembedded |

Use the same branch in every layer. This layer has:

| Branch | Yocto Project release |
| ------ | --------------------- |
| `master` | garburn (in development) |
| `wrynose` | 6.0 LTS |
| `walnascar` | 5.2, no longer maintained upstream |

## Adding the layer

```sh
bitbake-layers add-layer ../meta-openembedded/meta-oe
bitbake-layers add-layer ../meta-open-ep
```

## User-space demos

`pixpaper-examples` builds the programs of
[linux-user-space-examples](https://github.com/open-ep/linux-user-space-examples)
that support libgpiod 2.x. Install the package of your board:

```
IMAGE_INSTALL:append = " pixpaper-examples-kakip"
```

| Package | Panels |
| ------- | ------ |
| `pixpaper-examples-kakip` | 2.13" color, 2.13" mono (robot eye), 2.13" dual (story), 4.26" mono |
| `pixpaper-examples-rk3588` | 4.26" mono |
| `pixpaper-examples-rpi5` | 2.13" mono, 4.26" mono |
| `pixpaper-examples` | all of the above |

The programs need `/dev/spidevX.Y` and `/dev/gpiochipN`. Enabling the SPI bus
and its spidev node is up to the BSP. The wiring is in the upstream repository.

The video and story demos play a file that is made on the host with the Python
scripts next to their sources. The layer does not package these files.

Not built: FRDM-IMX93, i.MX8MP, TOPST D3-G, Raspberry Pi 2, Milk-V Duo 256M,
and the 2.13" color demo for RK3588. Upstream they still use the libgpiod 1.x
API.

## Kernel driver (opt-in)

Linux 6.18 and later have a DRM driver for a 122x250 PIXPAPER panel
(`CONFIG_DRM_PIXPAPER`, compatible `mayqueen,pixpaper`). To build it as a module
with `linux-yocto`:

```
MACHINE_FEATURES:append = " pixpaper-drm"
IMAGE_INSTALL:append = " kernel-module-pixpaper"
```

The `linux-yocto` of walnascar (6.12) is too old for it. The panel also needs
a device tree node, which is not part of this layer.

Do not use the driver and the user-space demos on the same panel: both need the
same SPI device and GPIO lines.

## Contributing

Send patches as pull requests to the repository of this layer, with a
`Signed-off-by` line.

Maintainer: LiangCheng Wang <zaq14760@gmail.com>

## License

The metadata is under the MIT license, see [COPYING.MIT](COPYING.MIT). Each
recipe states the license of the software it builds.
