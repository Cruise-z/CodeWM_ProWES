"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
"""

import sys
from unittest.mock import patch

# Import all required modules from the tank_battle_game package
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_runtime_wiring():
    """Test that the main runtime components can be imported and instantiated."""
    # Test that all modules can be imported without errors
    assert Game is not None
    assert Tank is not None
    assert Projectile is not None
    assert Collision is not None
    assert State is not None
    
    # Test instantiation of core game components
    game = Game()
    assert game is not None
    
    tank = Tank()
    assert tank is not None
    
    projectile = Projectile()
    assert projectile is not None
    
    collision = Collision()
    assert collision is not None
    
    state = State()
    assert state is not None


def test_tank_movement():
    """Test basic tank movement functionality."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    
    # Store initial position
    initial_x = tank._x
    initial_y = tank._y
    
    # Move the tank
    tank.move(distance=1.0)
    
    # Verify position changed as expected
    assert tank._x == initial_x + 0.1
    assert tank._y == initial_y + 0.1


def test_projectile_activation():
    """Test projectile activation and deactivation."""
    projectile = Projectile(x=0.0, y=0.0, direction=0.0)
    
    # Initially inactive
    assert not projectile.is_active()
    
    # Activate projectile
    projectile.activate()
    assert projectile.is_active()
    
    # Deactivate projectile
    projectile.deactivate()
    assert not projectile.is_active()


def test_collision_detection():
    """Test basic collision detection functionality."""
    collision = Collision()
    
    # Test no collision case
    tank_pos = (0.0, 0.0)
    proj_positions = [(10.0, 10.0), (5.0, 5.0)]
    
    result = collision.detect(tank_pos, proj_positions)
    assert result is None
    
    # Test collision case (within threshold)
    proj_positions = [(0.5, 0.5), (10.0, 10.0)]
    
    result = collision.detect(tank_pos, proj_positions)
    assert result is not None
    assert len(result) == 2
    assert result[0] == 0  # tank index
    assert result[1] in [0, 1]  # projectile index


def test_state_management():
    """Test basic game state management."""
    state = State()
    
    # Test initial state
    assert state.get_score() == 0
    assert not state.is_game_over()
    assert not state.is_round_complete()
    
    # Test score manipulation
    state.increment_score(10)
    assert state.get_score() == 10
    
    # Test game over state
    state.set_game_over(True)
    assert state.is_game_over()
    
    # Test round completion
    state.set_round_complete(True)
    assert state.is_round_complete()


def test_game_orchestration():
    """Test that the Game class can be instantiated and its methods called."""
    game = Game()
    
    # Verify all components are properly initialized
    assert game._tank is not None
    assert game._projectile is not None
    assert game._collision is not None
    assert game._state is not None
    
    # Test that run method executes without error
    try:
        game.run()
        # If we reach here, the method executed successfully
        assert True
    except Exception as e:
        # If there was an exception, fail the test
        assert False, f"Game.run() raised an exception: {e}"


def test_main_function():
    """Test the main function from Main.py."""
    # We don't actually run main() since it calls game.run() which might have side effects
    # Instead, we verify the function exists and can be imported
    try:
        from Main import main
        assert main is not None
        # Verify function signature
        import inspect
        sig = inspect.signature(main)
        assert 'return' in str(sig.return_annotation)
    except ImportError:
        assert False, "Could not import main function from Main"