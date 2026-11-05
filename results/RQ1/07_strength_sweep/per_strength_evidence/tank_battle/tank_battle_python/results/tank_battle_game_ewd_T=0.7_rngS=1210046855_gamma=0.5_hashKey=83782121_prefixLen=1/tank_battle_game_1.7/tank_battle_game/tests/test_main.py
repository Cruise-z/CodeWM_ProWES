"""
Protocol test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design document.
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


def test_tank_movement():
    """Test that the Tank can move without errors."""
    tank = Tank()
    # Store initial position
    initial_x = tank._x_position
    initial_y = tank._y_position
    
    # Move the tank
    tank.move()
    
    # Check that position has changed
    assert tank._x_position > initial_x
    assert tank._y_position > initial_y


def test_tank_firing():
    """Test that the Tank can fire without errors."""
    tank = Tank()
    
    # Initially not firing
    assert tank._is_firing is False
    
    # Fire the tank
    tank.fire()
    
    # Check that firing state is set
    assert tank._is_firing is True


def test_projectile_activation():
    """Test that the Projectile can be activated with correct parameters."""
    projectile = Projectile()
    
    # Activate projectile
    projectile.activate(10.0, 20.0, 5.0, 3.0)
    
    # Check that activation worked correctly
    assert projectile._is_active is True
    assert projectile._x_position == 10.0
    assert projectile._y_position == 20.0
    assert projectile._x_velocity == 5.0
    assert projectile._y_velocity == 3.0


def test_projectile_deactivation():
    """Test that the Projectile can be deactivated."""
    projectile = Projectile()
    
    # First activate it
    projectile.activate(10.0, 20.0, 5.0, 3.0)
    assert projectile._is_active is True
    
    # Then deactivate it
    projectile.deactivate()
    
    # Check that deactivation worked
    assert projectile._is_active is False


def test_collision_detection():
    """Test that Collision can detect collisions between objects."""
    collision = Collision()
    
    # Test collision when objects are close
    tank_pos = (0.0, 0.0)
    projectile_pos = (0.5, 0.5)
    assert collision.detect(tank_pos, projectile_pos) is True
    
    # Test no collision when objects are far apart
    tank_pos = (0.0, 0.0)
    projectile_pos = (2.0, 2.0)
    assert collision.detect(tank_pos, projectile_pos) is False


def test_state_update():
    """Test that State can update game state correctly."""
    state = State()
    
    # Initially score should be 0
    assert state.get_score() == 0
    
    # Update state
    state.update()
    
    # Score should have increased
    assert state.get_score() == 1
    
    # Update multiple times to trigger game over condition
    for _ in range(9):
        state.update()
    
    # Game should be over now
    assert state.is_game_over() is True
    assert state.get_winner() == "Player"


def test_game_run_method_exists():
    """Test that the Game class has a run method that can be called."""
    game = Game()
    
    # This should not raise an exception
    try:
        game.run()
        assert True  # If we reach here, method exists and runs without error
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")


def test_module_imports():
    """Test that all required modules can be imported successfully."""
    # These imports should not raise ImportError
    from tank_battle_game.game import Game
    from tank_battle_game.tank import Tank
    from tank_battle_game.projectile import Projectile
    from tank_battle_game.collision import Collision
    from tank_battle_game.state import State
    
    # Verify we can create instances
    assert Game() is not None
    assert Tank() is not None
    assert Projectile() is not None
    assert Collision() is not None
    assert State() is not None