"""
Minimal headless demonstration of the Flappy Bird game.
This file provides a simple runtime entrypoint that creates a game,
configures pipes deterministically, and steps through the game logic
without any GUI or real-time input.
"""

from flappy_bird_game import Game


def main():
    """Run a minimal deterministic demo of the Flappy Bird game."""
    # Create game with standard parameters
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )

    # Add some pipes deterministically
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    game.add_pipe(x=500, width=60, gap_y=300, gap_size=150)
    game.add_pipe(x=700, width=60, gap_y=200, gap_size=150)

    print("Starting Flappy Bird simulation...")
    print(f"Initial state: {game.get_state()}")

    # Run a few steps
    for step in range(20):
        # Occasionally flap to demonstrate the mechanic
        if step == 5:
            game.flap()
        elif step == 10:
            game.flap()

        game.step()
        state = game.get_state()
        print(f"Step {step}: score={state['score']}, "
              f"bird_y={state['bird']['y']:.1f}, "
              f"game_state={state['state']}")

        # Stop if game is over
        if state['state'] == 'game_over':
            print("Game Over!")
            break

    # Reset and run again
    print("\nResetting game...")
    game.reset()
    print(f"After reset: {game.get_state()}")

    # Run a few more steps
    for step in range(10):
        game.step()
        state = game.get_state()
        print(f"Step {step}: score={state['score']}, "
              f"bird_y={state['bird']['y']:.1f}, "
              f"game_state={state['state']}")


if __name__ == "__main__":
    main()