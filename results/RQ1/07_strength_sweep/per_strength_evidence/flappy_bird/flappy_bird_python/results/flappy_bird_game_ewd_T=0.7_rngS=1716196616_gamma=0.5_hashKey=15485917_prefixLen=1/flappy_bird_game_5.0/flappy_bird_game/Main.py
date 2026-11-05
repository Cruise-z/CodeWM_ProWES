"""
A minimal headless demonstration of the Flappy Bird game mechanics.
This file serves as the runtime entry point and provides a basic
demonstration of the deterministic game behavior without GUI or real-time input.
"""

from flappy_bird_game.game import Game


def main():
    """Run a simple demonstration of the Flappy Bird game mechanics."""
    # Initialize game with standard parameters
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add some pipes deterministically
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    game.add_pipe(x=500, width=50, gap_y=200, gap_size=150)
    game.add_pipe(x=700, width=50, gap_y=300, gap_size=150)
    
    print("Starting Flappy Bird demonstration...")
    print(f"Initial state: {game.get_state()}")
    
    # Run a few steps to demonstrate the mechanics
    for step in range(10):
        print(f"\nStep {step + 1}:")
        
        # Occasionally flap to demonstrate vertical movement
        if step % 3 == 0:
            game.flap()
            print("  Bird flapped!")
        
        # Step the game forward
        game.step()
        
        # Print current game state
        state = game.get_state()
        print(f"  Bird position: ({game.bird.x:.1f}, {game.bird.y:.1f})")
        print(f"  Bird velocity: {game.bird.vy:.1f}")
        print(f"  Score: {state['score']}")
        print(f"  Game state: {state['state']}")
        
        # Check if game is over
        if state['state'] == 'game_over':
            print("  Game Over!")
            break
    
    # Reset and run another demonstration
    game.reset()
    print("\n--- Resetting game ---")
    print(f"Reset state: {game.get_state()}")
    
    # Demonstrate scoring
    for step in range(15):
        game.step()
        state = game.get_state()
        
        if state['score'] > 0:
            print(f"Scored! Current score: {state['score']}")
            break
        
        print(f"Step {step + 1}: Bird at ({game.bird.x:.1f}, {game.bird.y:.1f}), Score: {state['score']}")
    
    print("\nDemonstration complete!")


if __name__ == "__main__":
    main()