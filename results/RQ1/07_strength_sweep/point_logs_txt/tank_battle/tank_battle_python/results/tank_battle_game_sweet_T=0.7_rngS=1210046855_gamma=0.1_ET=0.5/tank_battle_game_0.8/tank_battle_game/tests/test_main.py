"""
Protocol test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
as specified in the task requirements.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    game = Game()
    
    # Verify that all required components are properly instantiated
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that the Tank class can move."""
    tank = Tank()
    
    # Since the move method currently just prints, we verify it exists
    # and can be called without error
    try:
        tank.move()
        assert True  # If no exception is raised, the test passes
    except Exception:
        pytest.fail("Tank.move() should not raise an exception")


def test_tank_firing():
    """Test that the Tank class can fire."""
    tank = Tank()
    
    # Since the fire method currently just prints, we verify it exists
    # and can be called without error
    try:
        tank.fire()
        assert True  # If no exception is raised, the test passes
    except Exception:
        pytest.fail("Tank.fire() should not raise an exception")


def test_projectile_movement():
    """Test that the Projectile class can move."""
    projectile = Projectile()
    
    # Since the move method currently just prints, we verify it exists
    # and can be called without error
    try:
        projectile.move()
        assert True  # If no exception is raised, the test passes
    except Exception:
        pytest.fail("Projectile.move() should not raise an exception")


def test_projectile_interaction():
    """Test that the Projectile class can interact."""
    projectile = Projectile()
    
    # Since the interact method currently just prints, we verify it exists
    # and can be called without error
    try:
        projectile.interact()
        assert True  # If no exception is raised, the test passes
    except Exception:
        pytest.fail("Projectile.interact() should not raise an exception")


def test_collision_detection():
    """Test that the Collision class can detect collisions."""
    collision = Collision()
    
    # Since the detect method currently just prints and returns False,
    # we verify it exists and can be called without error
    try:
        result = collision.detect()
        assert isinstance(result, bool)
        assert result is False  # Default behavior
    except Exception:
        pytest.fail("Collision.detect() should not raise an exception")


def test_state_update():
    """Test that the State class can update game state."""
    state = State()
    
    # Since the update method currently just prints, we verify it exists
    # and can be called without error
    try:
        state.update()
        assert True  # If no exception is raised, the test passes
    except Exception:
        pytest.fail("State.update() should not raise an exception")


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    
    # Verify that the run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_runtime_wiring():
    """Test basic runtime wiring by creating a full game instance."""
    # This test ensures that all modules can be imported and connected properly
    # as required by the protocol
    
    # Import all necessary modules
    from tank_battle_game.game import Game
    from tank_battle_game.tank import Tank
    from tank_battle_game.projectile import Projectile
    from tank_battle_game.collision import Collision
    from tank_battle_game.state import State
    
    # Create instances of all components
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    game = Game()
    
    # Verify all instances are created correctly
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)
    assert isinstance(game, Game)
    
    # Verify that the game has all expected components
    assert hasattr(game, 'tank')
    assert hasattr(game, 'projectile')
    assert hasattr(game, 'collision')
    assert hasattr(game, 'state')
    
    # Verify that components are the right types
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)