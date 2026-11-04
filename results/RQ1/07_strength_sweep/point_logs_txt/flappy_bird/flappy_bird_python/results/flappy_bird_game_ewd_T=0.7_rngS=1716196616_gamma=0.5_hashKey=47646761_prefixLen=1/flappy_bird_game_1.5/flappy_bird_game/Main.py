"""
A minimal headless demonstration of the Flappy Bird game.
This file serves as the runtime entry point and shows basic game flow
without any GUI or real-time input.
"""

from flappy_bird_game import Game


def main():
    """Run a simple deterministic game simulation."""
    # Create game with standard parameters
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Add some pipes deterministically
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    game.add_pipe(x=500, width=60, gap_y=300, gap_size=150)
    game.add_pipe(x=700, width=60, gap_y=250, gap_size=150)
    
    print("Starting Flappy Bird simulation...")
    print(f"Initial state: {game.get_state()}")
    
    # Run a few steps
    for step in range(10):
        print(f"\nStep {step + 1}:")
        
        # Occasionally flap to demonstrate the mechanic
        if step == 3:
            game.flap()
            print("  Bird flapped!")
        
        # Step the game forward
        game.step()
        
        # Print current state
        state = game.get_state()
        print(f"  Bird position: ({state['bird']['x']:.1f}, {state['bird']['y']:.1f})")
        print(f"  Bird velocity: {state['bird']['vy']:.1f}")
        print(f"  Score: {state['score']}")
        print(f"  Game state: {state['state']}")
        
        # Check if game is over
        if state['state'] == 'game_over':
            print("  Game Over!")
            break
    
    # Reset and run another sequence
    print("\nResetting game...")
    game.reset()
    print(f"After reset: {game.get_state()}")
    
    # Run a few more steps to show reset works
    for step in range(5):
        game.step()
        state = game.get_state()
        print(f"Step {step + 1} after reset - Bird position: ({state['bird']['x']:.1f}, {state['bird']['y']:.1f})")


if __name__ == "__main__":
    main()