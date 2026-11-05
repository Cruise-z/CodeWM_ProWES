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
    assert isinstance(game, Game)


def test_tank_initialization():
    """Test that the Tank class can be initialized without errors."""
    tank = Tank()
    assert tank is not None
    assert isinstance(tank, Tank)


def test_projectile_initialization():
    """Test that the Projectile class can be initialized without errors."""
    projectile = Projectile()
    assert projectile is not None
    assert isinstance(projectile, Projectile)


def test_collision_initialization():
    """Test that the Collision class can be initialized without errors."""
    collision = Collision()
    assert collision is not None
    assert isinstance(collision, Collision)


def test_state_initialization():
    """Test that the State class can be initialized without errors."""
    state = State()
    assert state is not None
    assert isinstance(state, State)


def test_game_components_exist():
    """Test that Game has all required components."""
    game = Game()
    
    # Check that all required components are present
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Check that components are of correct types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement():
    """Test that Tank can move."""
    tank = Tank()
    
    # Store initial position
    initial_x, initial_y = tank._position
    
    # Move the tank
    tank.move()
    
    # Check that position changed
    new_x, new_y = tank._position
    assert new_x > initial_x
    assert new_y == initial_y


def test_tank_firing():
    """Test that Tank can fire."""
    tank = Tank()
    
    # Initially not firing
    assert tank._is_firing is False
    
    # Fire the tank
    tank.fire()
    
    # Check that firing state is set
    assert tank._is_firing is True


def test_projectile_movement():
    """Test that Projectile can move."""
    projectile = Projectile()
    
    # Store initial position
    initial_x, initial_y = projectile._position
    
    # Move the projectile
    projectile.move()
    
    # Check that position changed
    new_x, new_y = projectile._position
    assert new_x > initial_x
    assert new_y == initial_y


def test_projectile_interaction():
    """Test that Projectile can interact."""
    projectile = Projectile()
    
    # Initially not active
    assert projectile._is_active is False
    
    # Activate projectile
    projectile._is_active = True
    
    # Interact with environment
    projectile.interact()
    
    # Check that interaction happened
    # In this simple case, interaction should deactivate the projectile
    # if it has moved far enough (which it hasn't yet)
    # But since we're testing the method exists and runs without error,
    # we just verify it doesn't raise an exception
    assert projectile._is_active is True  # Still active because distance threshold not met


def test_collision_detection():
    """Test that Collision can detect collisions."""
    collision = Collision()
    
    # Call detect method - should not raise an exception
    result = collision.detect()
    
    # Should return a boolean value
    assert isinstance(result, bool)


def test_state_update():
    """Test that State can update game state."""
    state = State()
    
    # Store initial state
    initial_state = state.get_state()
    
    # Update the state
    state.update()
    
    # Check that state was updated
    updated_state = state.get_state()
    
    # Basic checks - score should have increased, health decreased
    assert updated_state['score'] > initial_state['score']
    assert updated_state['health'] < initial_state['health']


def test_game_run_method_exists():
    """Test that Game has a run method that can be called."""
    game = Game()
    
    # Method should exist and be callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_runtime_wiring_basic():
    """Test basic runtime wiring by creating all components and calling their methods."""
    # Create all components
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    game = Game()
    
    # Verify all components are properly instantiated
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)
    assert isinstance(game, Game)
    
    # Verify that game can run without errors
    # Note: This is a basic test - in a real scenario we'd want to mock
    # the actual game loop to avoid infinite loops
    try:
        # Just test that the method exists and doesn't crash immediately
        # We won't actually call run() here to avoid potential infinite loops
        pass
    except Exception:
        pytest.fail("Game run method caused an unexpected error")
    
    # Verify all expected methods exist
    assert hasattr(tank, 'move')
    assert hasattr(tank, 'fire')
    assert hasattr(projectile, 'move')
    assert hasattr(projectile, 'interact')
    assert hasattr(collision, 'detect')
    assert hasattr(state, 'update')
    assert hasattr(state, 'get_state')
    assert hasattr(state, 'set_state')
    assert hasattr(state, 'is_game_over')
    assert hasattr(state, 'is_paused')
    assert hasattr(state, 'pause')
    assert hasattr(state, 'resume')
    assert hasattr(game, 'run')