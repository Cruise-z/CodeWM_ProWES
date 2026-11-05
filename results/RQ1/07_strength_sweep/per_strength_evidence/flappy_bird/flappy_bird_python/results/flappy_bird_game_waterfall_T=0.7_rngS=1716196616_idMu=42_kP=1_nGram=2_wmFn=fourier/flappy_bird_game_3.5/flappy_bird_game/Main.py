"""
Minimal headless demonstration of the Flappy Bird game.
This file serves as the runtime entry point and shows basic usage
of the flappy_bird_game package without any GUI or real-time input.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.bird import Bird
from flappy_bird_game.pipe import Pipe


def main():
    """Run a minimal demonstration of the Flappy Bird game."""
    # Initialize game with standard dimensions and physics
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )

    # Add some pipes at fixed positions
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    game.add_pipe(x=500, width=50, gap_y=300, gap_size=150)
    game.add_pipe(x=700, width=50, gap_y=250, gap_size=150)

    print("Starting Flappy Bird simulation...")
    print(f"Initial state: {game.get_state()}")

    # Run a few steps to demonstrate the game loop
    for step in range(10):
        print(f"\nStep {step + 1}:")
        
        # Perform a flap action half the time to show different behaviors
        if step % 2 == 0:
            game.flap()
            print("  Bird flapped!")

        # Step the game forward
        game.step()
        
        # Print current game state
        state = game.get_state()
        print(f"  Score: {state['score']}")
        print(f"  Bird position: ({state['bird']['x']:.1f}, {state['bird']['y']:.1f})")
        print(f"  Bird velocity: {state['bird']['vy']:.1f}")
        print(f"  Pipes: {len(state['pipes'])}")
        print(f"  Game state: {state['state']}")

        # Check if game is over
        if state['state'] == 'game_over':
            print("  Game Over!")
            break

    # Reset and run a longer sequence to show scoring
    print("\nResetting game...")
    game.reset()
    
    # Add a single pipe and run until completion
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    print("Running until completion...")
    while game.get_state()['state'] in ('running', 'completed'):
        # Flap every other step
        if game.get_state()['score'] % 2 == 0:
            game.flap()
        
        game.step()
        state = game.get_state()
        
        if state['state'] == 'game_over':
            print("  Game Over!")
            break
        elif state['state'] == 'completed':
            print("  Game Completed!")
            break

    print(f"Final score: {state['score']}")
    print("Demo finished!")


if __name__ == "__main__":
    main()