"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring works correctly and
validates one small core rule from the game logic.
"""

import sys
from pathlib import Path

# Add the project root to the Python path to allow imports
project_root = Path(__file__).parent.parent
sys.path.insert(0, str(project_root))

from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    game = Game()
    
    # Verify that all required components are properly instantiated
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_core_rule_collision_detection():
    """Test one small core rule: collision detection returns expected value."""
    collision = Collision()
    
    # The collision detection should return a boolean value
    result = collision.detect()
    
    # In our simplified implementation, it always returns True
    assert isinstance(result, bool)
    assert result is True


def test_runtime_wiring():
    """Test basic runtime wiring by running the game's run method."""
    game = Game()
    
    # The run method should execute without raising exceptions
    # We're not actually testing behavior here, just that it doesn't crash
    try:
        game.run()
        # If we reach here, the method executed without exception
        assert True
    except Exception as e:
        # If an exception occurred, fail the test
        assert False, f"Game.run() raised an exception: {e}"


if __name__ == "__main__":
    # Run the tests when this file is executed directly
    test_game_initialization()
    test_core_rule_collision_detection()
    test_runtime_wiring()
    print("All tests passed!")