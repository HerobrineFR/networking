package fr.herobrine.network.movement

import fr.herobrine.network.AbstractPacket
import fr.herobrine.network.PacketInfo
import fr.herobrine.util.identifier
import net.minecraft.network.codec.ByteBufCodecs
import net.minecraft.network.codec.StreamCodec

/**
 * Packet envoyé au serveur afin d'indiquer qui gère le double saut du joueur. Envoyé à la connexion,
 * si le serveur écoute ce channel, puis à chaque changement de l'option. Tant qu'il n'a rien reçu,
 * le serveur gère lui-même le double saut.
 *
 * @property clientSide `true` si le client gère lui-même le double saut, `false` s'il le laisse au serveur
 */
data class ServerboundDoubleJumpSidePacket(
    val clientSide: Boolean
): AbstractPacket() {
    override fun packetInfo() = PACKET_INFO

    companion object {
        @JvmField
        val PACKET_INFO = PacketInfo(
            identifier = identifier("herobrine:movement/double_jump_side"),
            streamCodec = StreamCodec.composite(
                ByteBufCodecs.BOOL, ServerboundDoubleJumpSidePacket::clientSide,
                ::ServerboundDoubleJumpSidePacket
            )
        )
    }
}
