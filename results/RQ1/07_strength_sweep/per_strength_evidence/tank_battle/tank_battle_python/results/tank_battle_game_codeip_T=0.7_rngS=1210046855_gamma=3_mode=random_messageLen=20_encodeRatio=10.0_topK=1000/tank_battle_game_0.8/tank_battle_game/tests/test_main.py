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
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement():
    """Test that the Tank class can move."""
    tank = Tank(x=0.0, y=0.0)
    initial_x = tank._x
    initial_y = tank._y
    
    tank.move(distance=2.0)
    
    # Check that tank moved
    assert tank._x > initial_x
    assert tank._y > initial_y


def test_tank_firing():
    """Test that the Tank class can fire a projectile."""
    tank = Tank()
    result = tank.fire()
    
    # Check that firing returns expected result
    assert result == "Projectile fired"


def test_projectile_movement():
    """Test that the Projectile class can move."""
    projectile = Projectile(x=0.0, y=0.0)
    initial_x = projectile._x
    initial_y = projectile._y
    
    projectile.move(distance=2.0)
    
    # Check that projectile moved
    assert projectile._x > initial_x
    assert projectile._y > initial_y


def test_projectile_interaction():
    """Test that the Projectile class can interact with environment."""
    projectile = Projectile()
    result = projectile.interact()
    
    # Check that interaction returns expected result
    assert result == "Projectile interacted with environment"


def test_collision_detection():
    """Test that the Collision class can detect collisions."""
    collision = Collision()
    
    # Test collision when objects are close
    tank_pos = (0.0, 0.0)
    proj_pos = (0.5, 0.5)
    collision_result = collision.detect(tank_pos, proj_pos)
    
    # Check that collision was detected
    assert collision_result is True
    
    # Test no collision when objects are far apart
    tank_pos = (0.0, 0.0)
    proj_pos = (2.0, 2.0)
    collision_result = collision.detect(tank_pos, proj_pos)
    
    # Check that no collision was detected
    assert collision_result is False


def test_state_update():
    """Test that the State class can update game state."""
    state = State()
    
    # Check initial state
    initial_state = state.get_state()
    assert initial_state["score"] == 0
    assert initial_state["health"] == 100
    assert initial_state["round"] == 1
    assert initial_state["game_over"] is False
    assert initial_state["winner"] is None
    
    # Update state with projectile hit
    state.update(event="projectile_hit")
    
    # Check that score increased
    updated_state = state.get_state()
    assert updated_state["score"] == 10
    
    # Update state with tank damage
    state.update(event="tank_damage")
    
    # Check that health decreased
    updated_state = state.get_state()
    assert updated_state["health"] == 80
    
    # Update state with game won
    state.update(event="game_won")
    
    # Check that game is over and player won
    updated_state = state.get_state()
    assert updated_state["game_over"] is True
    assert updated_state["winner"] == "Player"


def test_game_run():
    """Test that the Game class can run without errors."""
    game = Game()
    
    # This test just ensures the run method doesn't raise exceptions
    # It doesn't verify actual game behavior since that would require
    # more complex mocking/stubbing
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception:
        pytest.fail("Game.run() raised an exception")


def test_module_imports():
    """Test that all required modules can be imported successfully."""
    # These imports should not raise ImportError
    from tank_battle_game.game import Game
    from tank_battle_game.tank import Tank
    from tank_battle_game.projectile import Projectile
    from tank_battle_game.collision import Collision
    from tank_battle_game.state import State
    
    # Verify that we can create instances of all classes
    game = Game()
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify all instances were created successfully
    assert game is not None
    assert tank is not None
    assert projectile is not None
    assert collision is not None
    assert state is not None