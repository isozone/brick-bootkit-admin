package cn.net.rjnetwork.qixiaozhu.spi.machine;

import cn.net.rjnetwork.qixiaozhu.machine.MachineCodeInfo;
import cn.net.rjnetwork.qixiaozhu.machine.MachineCodeValidateResponse;
import cn.net.rjnetwork.qixiaozhu.machine.MachineHardwareInfo;

/**
 * Public machine-code query contract.
 *
 * <p>Plugins read the host machine identity through this contract instead of
 * re-implementing hardware fingerprinting: the host persists the code in the
 * system dictionary and a stable file so it survives redeploys, and plugins
 * that need it (license binding, market orders, device fingerprinting) must
 * see the same value the host reports.</p>
 */
public interface MachineCodeProvider {

    /**
     * The host's current machine code (formatted {@code XXXXXXXX-...} form).
     *
     * @return machine code, never {@code null}
     */
    String current();

    /**
     * The raw (unformatted) machine code used for comparisons.
     *
     * @return raw machine code, never {@code null}
     */
    default String currentRaw() {
        return current();
    }

    /**
     * Full machine-code detail: formatted/raw code, validity flag, hardware
     * snapshot and generation time.
     *
     * @return machine code info, never {@code null}
     */
    MachineCodeInfo info();

    /**
     * Whether a candidate code has the expected machine-code shape.
     *
     * @param machineCode candidate code
     * @return {@code true} when the format is valid
     */
    boolean isValidFormat(String machineCode);

    /**
     * Validate a candidate code against the host's current machine code.
     *
     * @param machineCode candidate code in any accepted form
     * @return validation result with a human-readable message
     */
    MachineCodeValidateResponse validate(String machineCode);

    /**
     * Hardware fingerprint components collected by the host (MAC/CPU/board/
     * disk/system/runtime), for diagnostics and support bundles.
     *
     * @return hardware info snapshot, never {@code null}
     */
    MachineHardwareInfo hardwareInfo();
}
