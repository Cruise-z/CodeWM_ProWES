"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
"""

import sys
import os

# Add the project root to the Python path to allow imports
sys.path.insert(0, os.path.dirname(os.path.dirname(os.path.abspath(__file__))))

from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_runtime_wiring():
    """Test that all components can be imported and instantiated correctly."""
    # Test that we can create instances of all core components
    game = Game()
    tank = Tank()
    projectile = Projectile(0.0, 0.0)
    collision = Collision()
    state = State()
    
    # Verify that components are properly initialized
    assert isinstance(game, Game)
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)
    
    # Verify initial state of tank
    assert tank._x == 0.0
    assert tank._y == 0.0
    assert tank._can_fire_flag is True
    
    # Verify initial state of projectile
    assert projectile._x == 0.0
    assert projectile._y == 0.0
    assert projectile._speed == 5.0
    
    # Verify initial state of collision detector
    assert collision._collision_threshold == 1.0
    
    # Verify initial state of game state
    assert state._score == 0
    assert state._game_over is False


def test_core_rule_collision_detection():
    """Test one small core rule: collision detection between projectile and tank."""
    # Create a tank at position (0, 0)
    tank = Tank()
    tank._x = 0.0
    tank._y = 0.0
    
    # Create a projectile at position (0.5, 0.5) - within collision threshold
    projectile = Projectile(0.5, 0.5)
    
    # Create collision detector
    collision = Collision()
    
    # Test collision detection
    result = collision.detect(projectile, tank)
    
    # Should collide since distance is sqrt(0.5^2 + 0.5^2) = sqrt(0.5) ≈ 0.707
    # Which is less than threshold of 1.0
    assert result is True
    
    # Test with a projectile that's too far away
    projectile_far = Projectile(2.0, 2.0)
    result_far = collision.detect(projectile_far, tank)
    
    # Should not collide since distance is sqrt(2^2 + 2^2) = sqrt(8) ≈ 2.828
    # Which is greater than threshold of 1.0
    assert result_far is False


def test_game_flow_integration():
    """Test integration of core components in a simple game flow."""
    # Create game instance
    game = Game()
    
    # Verify initial state
    assert game.tank._x == 0.0
    assert game.tank._y == 0.0
    assert game.projectile is None
    
    # Simulate one frame of game execution
    # Move the tank
    game.tank.move()
    
    # Check that tank moved
    assert game.tank._x == 1.0
    assert game.tank._y == 1.0
    
    # Fire projectile
    if game.tank.can_fire():
        game.projectile = game.tank.fire()
    
    # Check that projectile was created
    assert game.projectile is not None
    assert game.projectile._x == 1.0  # Tank's position after moving
    assert game.projectile._y == 1.0
    
    # Move projectile
    game.projectile.move()
    
    # Check that projectile moved
    assert game.projectile._x == 6.0  # Original position (1.0) + speed (5.0)
    
    # Interact with environment (this is a no-op in current implementation)
    game.projectile.interact()
    
    # Check that projectile still exists and has correct position
    assert game.projectile._x == 6.0
    
    # Test collision detection (should return False initially since they're far apart)
    collision_result = game.collision.detect(game.projectile, game.tank)
    assert collision_result is False
    
    # Move tank closer to projectile to trigger collision
    game.tank._x = 5.5
    game.tank._y = 5.5
    
    # Now test collision again
    collision_result = game.collision.detect(game.projectile, game.tank)
    assert collision_result is True
    
    # Update game state due to collision
    game.state.update()
    
    # Check that state was updated
    assert game.state._score == 1
    assert game.state._game_over is False  # Score is 1, not enough for win condition


if __name__ == "__main__":
    # Run the tests when script is executed directly
    test_runtime_wiring()
    test_core_rule_collision_detection()
    test_game_flow_integration()
    print("All tests passed!")