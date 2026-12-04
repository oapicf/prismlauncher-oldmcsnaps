<?php
declare(strict_types=1);

namespace App\DTO;

use Articus\DataTransfer\Annotation as DTA;

/**
 */
class OldSnapshot
{
    /**
     * PrismLauncher&#39;s identifier for the Minecraft version.
     * @DTA\Data(field="id")
     * @DTA\Validator(name="Scalar", options={"type":"string"})
     * @var string|null
     */
    public $id;

    /**
     * Minecraft Wiki page for the version.
     * @DTA\Data(field="wiki")
     * @DTA\Validator(name="Scalar", options={"type":"string"})
     * @var string|null
     */
    public $wiki;

    /**
     * URL of the archived Minecraft version JSON. Use this value as the authoritative location of the version metadata; do not assume its filename can always be derived from &#x60;id&#x60;.
     * @DTA\Data(field="url")
     * @DTA\Validator(name="Scalar", options={"type":"string"})
     * @var string|null
     */
    public $url;

    /**
     * SHA-1 digest of the archived client JAR.
     * @DTA\Data(field="sha1")
     * @DTA\Validator(name="Scalar", options={"type":"string"})
     * @DTA\Validator(name="Regex", options={"pattern":"/^[0-9a-fA-F]{40}$/"})
     * @var string|null
     */
    public $sha1;

    /**
     * Size of the archived client JAR in bytes.
     * @DTA\Data(field="size")
     * @DTA\Validator(name="Scalar", options={"type":"int"})
     * @DTA\Validator(name="GreaterThan", options={"min":0, "inclusive":true})
     * @var int|null
     */
    public $size;

    /**
     * Direct URL of the archived Minecraft client JAR.
     * @DTA\Data(field="jar")
     * @DTA\Validator(name="Scalar", options={"type":"string"})
     * @var string|null
     */
    public $jar;

}
