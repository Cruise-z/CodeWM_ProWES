"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized without errors."""
    game = Game()
    assert game is not None


def test_game_components_exist():
    """Test that all required components are properly initialized in the Game class."""
    game = Game()
    
    # Verify that all expected components are present
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Verify that components are of correct types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement():
    """Test basic tank movement functionality."""
    tank = Tank(position=(0.0, 0.0), direction=0.0)
    
    # Store initial position
    initial_pos = tank.get_position()
    
    # Move the tank
    tank.move()
    
    # Position should have changed
    new_pos = tank.get_position()
    assert new_pos != initial_pos
    
    # Verify that position is updated correctly (should move in x direction)
    assert new_pos[0] > initial_pos[0]
    assert new_pos[1] == initial_pos[1]


def test_projectile_activation():
    """Test projectile activation and deactivation."""
    projectile = Projectile()
    
    # Initially projectile should be inactive
    assert not projectile.is_active()
    
    # Activate projectile
    projectile.activate((10.0, 20.0), 45.0)
    assert projectile.is_active()
    
    # Check position and direction after activation
    assert projectile.get_position() == (10.0, 20.0)
    assert projectile.get_direction() == 45.0
    
    # Deactivate projectile
    projectile.deactivate()
    assert not projectile.is_active()


def test_collision_detection():
    """Test basic collision detection between tank and projectile."""
    tank = Tank(position=(0.0, 0.0), direction=0.0)
    projectile = Projectile(position=(20.0, 0.0), direction=0.0)
    
    collision_detector = Collision()
    
    # Should detect collision since distance is exactly 20 units (sum of radii)
    result = collision_detector.detect(tank, projectile)
    assert result is True
    
    # Move projectile further away
    projectile.activate((50.0, 0.0), 0.0)
    result = collision_detector.detect(tank, projectile)
    assert result is False


def test_game_state_management():
    """Test basic game state management."""
    state = State()
    
    # Default state should be running
    assert state.is_running() is True
    
    # Change state
    state.set_running(False)
    assert state.is_running() is False
    
    # Reset to running
    state.set_running(True)
    assert state.is_running() is True
    
    # Test score management
    assert state.get_score() == 0
    state.add_score(10)
    assert state.get_score() == 10
    
    # Test round management
    assert state.get_round() == 1
    state.next_round()
    assert state.get_round() == 2


def test_runtime_wiring():
    """Test that all components work together in the game loop structure."""
    # This test ensures that our core modules can be imported and instantiated
    # as expected by the runtime bootstrap (Main.py)
    
    # Import all the modules that Main.py uses
    from tank_battle_game.game import Game
    from tank_battle_game.tank import Tank
    from tank_battle_game.projectile import Projectile
    from tank_battle_game.collision import Collision
    from tank_battle_game.state import State
    
    # Create instances of all components
    game = Game()
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify that all components exist and are of correct type
    assert isinstance(game, Game)
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)
    
    # Verify that we can call methods on these components without errors
    # This simulates what happens during the game loop
    tank.move()
    projectile.move()
    projectile.activate((0.0, 0.0), 0.0)
    projectile.move()
    projectile.interact()
    
    # Verify that we can perform state updates
    state.update()
    
    # Verify that we can perform collision detection
    collision.detect(tank, projectile)
    
    # Verify that we can check if game is running
    assert state.is_running() is True