"""
Protocol test for the tank battle game.

This test file ensures that the basic runtime wiring and core game rules
are correctly implemented according to the protocol specification.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    game = Game()
    
    # Verify all required components are present
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    
    # Should not raise an exception
    try:
        game.run()
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")


def test_tank_movement_and_firing():
    """Test basic tank movement and firing functionality."""
    tank = Tank(position=(0.0, 0.0))
    
    # Test movement (should not raise exception)
    try:
        tank.move()
    except Exception as e:
        pytest.fail(f"Tank.move() raised an exception: {e}")
    
    # Test firing (should not raise exception)
    try:
        tank.fire()
    except Exception as e:
        pytest.fail(f"Tank.fire() raised an exception: {e}")


def test_projectile_movement_and_interaction():
    """Test basic projectile movement and interaction functionality."""
    projectile = Projectile(position=(0.0, 0.0), velocity=(1.0, 1.0))
    
    # Test movement (should not raise exception)
    try:
        projectile.move()
    except Exception as e:
        pytest.fail(f"Projectile.move() raised an exception: {e}")
    
    # Test interaction (should not raise exception)
    try:
        projectile.interact()
    except Exception as e:
        pytest.fail(f"Projectile.interact() raised an exception: {e}")


def test_collision_detection():
    """Test collision detection functionality."""
    collision = Collision()
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(1.0, 0.0), velocity=(0.0, 0.0))
    
    # Test collision detection (should not raise exception)
    try:
        result = collision.detect(tank, projectile)
        assert isinstance(result, bool)
    except Exception as e:
        pytest.fail(f"Collision.detect() raised an exception: {e}")


def test_game_state_management():
    """Test basic game state management functionality."""
    state = State()
    
    # Test initial state
    initial_state = state.get_state()
    assert 'score' in initial_state
    assert 'health' in initial_state
    assert 'level' in initial_state
    assert 'game_over' in initial_state
    
    # Test state update
    try:
        state.update()
    except Exception as e:
        pytest.fail(f"State.update() raised an exception: {e}")
    
    # Test setting state
    try:
        state.set_state({'score': 100, 'health': 50})
    except Exception as e:
        pytest.fail(f"State.set_state() raised an exception: {e}")


def test_protocol_compliance():
    """Test that all required modules are properly imported and functional."""
    # This test verifies that all modules mentioned in the protocol
    # can be imported and used without issues
    
    # Import all modules mentioned in the protocol
    from tank_battle_game.game import Game
    from tank_battle_game.tank import Tank
    from tank_battle_game.projectile import Projectile
    from tank_battle_game.collision import Collision
    from tank_battle_game.state import State
    
    # Create instances to verify they work
    game = Game()
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify all instances were created successfully
    assert isinstance(game, Game)
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)
    
    # Verify core functionality exists
    assert hasattr(game, 'run')
    assert hasattr(tank, 'move')
    assert hasattr(tank, 'fire')
    assert hasattr(projectile, 'move')
    assert hasattr(projectile, 'interact')
    assert hasattr(collision, 'detect')
    assert hasattr(state, 'update')
    assert hasattr(state, 'get_state')
    assert hasattr(state, 'set_state')