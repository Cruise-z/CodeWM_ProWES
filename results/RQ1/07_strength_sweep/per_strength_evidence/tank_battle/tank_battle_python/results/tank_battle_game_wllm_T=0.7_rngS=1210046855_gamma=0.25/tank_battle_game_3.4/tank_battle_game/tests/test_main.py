"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
to ensure the game components work together as expected.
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
    """Test that the game can be initialized and run without errors."""
    # Create a game instance
    game = Game()
    
    # Verify that all required components are properly initialized
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    
    # Verify that the game can be run (no exceptions thrown)
    try:
        # We don't actually run the game loop here since it would be infinite
        # Instead, we just verify the method exists and doesn't raise an error
        game.run()
    except Exception as e:
        assert False, f"Game.run() raised an exception: {e}"


def test_collision_detection():
    """Test the collision detection functionality with a simple case."""
    # Create game components
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(0.0, 0.0))
    collision_detector = Collision()
    
    # Test collision when tank and projectile are at the same position
    result = collision_detector.detect(tank, [projectile])
    assert result is True, "Expected collision when tank and projectile are at the same position"
    
    # Test no collision when tank and projectile are at different positions
    projectile2 = Projectile(position=(1.0, 1.0))
    result = collision_detector.detect(tank, [projectile2])
    assert result is False, "Expected no collision when tank and projectile are at different positions"


def test_game_state_management():
    """Test basic game state management functionality."""
    state = State()
    
    # Check initial state
    initial_state = state.get_state()
    assert initial_state['score'] == 0
    assert initial_state['health'] == 100
    assert initial_state['round'] == 1
    assert initial_state['game_over'] is False
    
    # Test incrementing score
    state.increment_score(10)
    updated_state = state.get_state()
    assert updated_state['score'] == 10
    
    # Test decrementing health
    state.decrement_health(20)
    updated_state = state.get_state()
    assert updated_state['health'] == 80
    
    # Test ending the game
    state.end_game()
    updated_state = state.get_state()
    assert updated_state['game_over'] is True


def test_tank_movement_and_firing():
    """Test tank movement and firing functionality."""
    tank = Tank(position=(5.0, 5.0), direction=45.0)
    
    # Verify initial state
    assert tank.position == (5.0, 5.0)
    assert tank.direction == 45.0
    
    # Test movement (just verify method exists and doesn't error)
    try:
        tank.move()
    except Exception as e:
        assert False, f"Tank.move() raised an exception: {e}"
    
    # Test firing (just verify method exists and doesn't error)
    try:
        tank.fire()
    except Exception as e:
        assert False, f"Tank.fire() raised an exception: {e}"


def test_projectile_movement_and_interaction():
    """Test projectile movement and interaction functionality."""
    projectile = Projectile(position=(10.0, 10.0), velocity=(1.0, 1.0))
    
    # Verify initial state
    assert projectile.position == (10.0, 10.0)
    assert projectile.velocity == (1.0, 1.0)
    
    # Test movement (just verify method exists and doesn't error)
    try:
        projectile.move()
    except Exception as e:
        assert False, f"Projectile.move() raised an exception: {e}"
    
    # Test interaction (just verify method exists and doesn't error)
    try:
        projectile.interact()
    except Exception as e:
        assert False, f"Projectile.interact() raised an exception: {e}"