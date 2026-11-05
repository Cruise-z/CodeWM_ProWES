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
    """Test that the Game class can be initialized correctly."""
    game = Game()
    
    # Verify that all required components are properly instantiated
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    
    # Verify that the run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_tank_movement_and_firing():
    """Test basic tank movement and firing functionality."""
    tank = Tank(x=10.0, y=20.0, direction=45.0)
    
    # Test that tank can move
    tank.move()
    
    # Test that tank can fire
    result = tank.fire()
    assert result is True


def test_projectile_movement_and_interaction():
    """Test basic projectile movement and interaction functionality."""
    projectile = Projectile(x=5.0, y=15.0, direction=90.0, speed=5.0)
    
    # Test that projectile can move
    projectile.move()
    
    # Test that projectile can interact
    result = projectile.interact()
    assert result is True


def test_collision_detection():
    """Test basic collision detection functionality."""
    collision = Collision()
    
    # Test that collision detection can be performed
    result = collision.detect()
    assert result is False


def test_game_state_management():
    """Test basic game state management functionality."""
    state = State()
    
    # Test initial state
    initial_state = state.get_state()
    assert initial_state["score"] == 0
    assert initial_state["health"] == 100
    assert initial_state["level"] == 1
    assert initial_state["game_over"] is False
    assert initial_state["winner"] is None
    
    # Test state update
    state.update()
    updated_state = state.get_state()
    assert updated_state["score"] == 10
    assert updated_state["health"] == 100
    assert updated_state["level"] == 1
    assert updated_state["game_over"] is False
    assert updated_state["winner"] is None
    
    # Test state reset
    state.reset()
    reset_state = state.get_state()
    assert reset_state["score"] == 0
    assert reset_state["health"] == 100
    assert reset_state["level"] == 1
    assert reset_state["game_over"] is False
    assert reset_state["winner"] is None


def test_runtime_wiring():
    """Test basic runtime wiring of all components."""
    # This test ensures that all modules can be imported and work together
    # as expected in the runtime environment
    
    # Import all required modules
    from tank_battle_game.game import Game
    from tank_battle_game.tank import Tank
    from tank_battle_game.projectile import Projectile
    from tank_battle_game.collision import Collision
    from tank_battle_game.state import State
    
    # Create instances of all classes
    game = Game()
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify that all components can be created without errors
    assert game is not None
    assert tank is not None
    assert projectile is not None
    assert collision is not None
    assert state is not None
    
    # Verify that the game can run without errors
    # Note: This doesn't actually run the full game loop, just verifies
    # that the method exists and doesn't throw an exception
    try:
        game.run()
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")