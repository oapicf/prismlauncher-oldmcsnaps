<?php
declare(strict_types=1);

namespace App\DTO;

use Articus\DataTransfer\Annotation as DTA;

class OldSnapshot
{
    /**
     * PrismLauncher&#39;s identifier for the Minecraft version.
     * @DTA\Data(field="id")
     * @DTA\Validator(name="Scalar", options={"type":"string"})
     */
    public ?string $id = null;

    /**
     * Minecraft Wiki page for the version.
     * @DTA\Data(field="wiki")
     * @DTA\Validator(name="Scalar", options={"type":"string"})
     */
    public ?string $wiki = null;

    /**
     * URL of the archived Minecraft version JSON. Use this value as the authoritative location of the version metadata; do not assume its filename can always be derived from &#x60;id&#x60;.
     * @DTA\Data(field="url")
     * @DTA\Validator(name="Scalar", options={"type":"string"})
     */
    public ?string $url = null;

    /**
     * SHA-1 digest of the archived client JAR.
     * @DTA\Data(field="sha1")
     * @DTA\Validator(name="Scalar", options={"type":"string"})
     * @DTA\Validator(name="Match", options={"pattern":"/^[0-9a-fA-F]{40}$/"})
     */
    public ?string $sha1 = null;

    /**
     * Size of the archived client JAR in bytes.
     * @DTA\Data(field="size")
     * @DTA\Validator(name="Scalar", options={"type":"int"})
     * @DTA\Validator(name="Range", options={"min":0})
     */
    public ?int $size = null;

    /**
     * Direct URL of the archived Minecraft client JAR.
     * @DTA\Data(field="jar")
     * @DTA\Validator(name="Scalar", options={"type":"string"})
     */
    public ?string $jar = null;

}
