"""
Protocol test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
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
    
    # Verify that all required components are present
    assert hasattr(game, '_tank')
    assert isinstance(game._tank, Tank)
    
    assert hasattr(game, '_projectile')
    assert game._projectile is None
    
    assert hasattr(game, '_collision')
    assert isinstance(game._collision, Collision)
    
    assert hasattr(game, '_state')
    assert isinstance(game._state, State)


def test_tank_movement():
    """Test that the Tank class can move properly."""
    tank = Tank(0.0, 0.0)
    
    # Test initial position
    assert tank._x == 0.0
    assert tank._y == 0.0
    
    # Move the tank
    tank.move(1.0, 2.0)
    
    # Verify new position
    assert tank._x == 1.0
    assert tank._y == 2.0


def test_tank_firing():
    """Test that the Tank class can fire a projectile."""
    tank = Tank(5.0, 5.0)
    
    # Fire a projectile
    projectile = tank.fire()
    
    # Verify that a projectile was created
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    
    # Verify projectile position matches tank position
    proj_x, proj_y = projectile.get_position()
    assert proj_x == 5.0
    assert proj_y == 5.0


def test_projectile_movement():
    """Test that the Projectile class can move properly."""
    projectile = Projectile(0.0, 0.0, 2.0)
    
    # Test initial position
    proj_x, proj_y = projectile.get_position()
    assert proj_x == 0.0
    assert proj_y == 0.0
    
    # Move the projectile
    projectile.move(1.0, 1.0)
    
    # Verify new position
    proj_x, proj_y = projectile.get_position()
    assert proj_x == 2.0  # 0 + 1 * 2
    assert proj_y == 2.0  # 0 + 1 * 2


def test_projectile_interaction():
    """Test that the Projectile class can interact properly."""
    projectile = Projectile(0.0, 0.0)
    
    # Test initial state
    assert projectile.is_active() is True
    
    # Interact with the projectile
    projectile.interact()
    
    # Verify projectile is now inactive
    assert projectile.is_active() is False


def test_collision_detection():
    """Test that the Collision class can detect collisions properly."""
    collision = Collision()
    
    # Create a tank at origin
    tank = Tank(0.0, 0.0)
    
    # Create a projectile at the same position
    projectile = Projectile(0.0, 0.0)
    
    # Test collision detection
    result = collision.detect(tank, projectile)
    assert result is True
    
    # Create a projectile at a different position
    projectile2 = Projectile(2.0, 2.0)
    
    # Test no collision
    result2 = collision.detect(tank, projectile2)
    assert result2 is False


def test_state_update():
    """Test that the State class can update game state properly."""
    state = State()
    
    # Test initial state
    assert state.get_score() == 0
    assert state.is_game_over() is False
    
    # Create a tank and inactive projectile
    tank = Tank(0.0, 0.0)
    projectile = Projectile(0.0, 0.0)
    projectile.interact()  # Make it inactive
    
    # Update state
    state.update(tank, projectile)
    
    # Verify score increased
    assert state.get_score() == 1
    
    # Test game over condition
    # Create another inactive projectile and update state
    projectile2 = Projectile(0.0, 0.0)
    projectile2.interact()
    state.update(tank, projectile2)
    
    # Score should be 2 now
    assert state.get_score() == 2
    
    # Game should still not be over
    assert state.is_game_over() is False


def test_game_run():
    """Test that the Game class can run without errors."""
    game = Game()
    
    # This should not raise any exceptions
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")