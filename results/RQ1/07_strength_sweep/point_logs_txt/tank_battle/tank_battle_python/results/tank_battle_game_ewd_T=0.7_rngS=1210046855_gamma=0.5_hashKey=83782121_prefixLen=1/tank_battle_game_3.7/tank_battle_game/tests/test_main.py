"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring works correctly and validates
one small core rule from the game logic.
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
    
    # Verify that all required components are initialized
    assert game._tank is not None
    assert game._projectile is not None
    assert game._collision is not None
    assert game._state is not None


def test_tank_movement():
    """Test that Tank can move properly."""
    tank = Tank(position=(0.0, 0.0), direction=0.0)
    
    # Store initial position
    initial_position = tank._position
    
    # Move the tank
    tank.move(distance=2.0)
    
    # Verify position changed
    assert tank._position != initial_position
    # Verify movement is correct (simple case)
    assert tank._position == (2.0, 2.0)


def test_projectile_movement():
    """Test that Projectile can move properly."""
    projectile = Projectile(position=(0.0, 0.0), velocity=(1.0, 1.0))
    
    # Store initial position
    initial_position = projectile._position
    
    # Move the projectile
    projectile.move()
    
    # Verify position changed
    assert projectile._position != initial_position
    # Verify movement is correct (simple case)
    assert projectile._position == (2.0, 2.0)


def test_collision_detection():
    """Test that Collision can detect collisions properly."""
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(0.5, 0.5))
    
    collision = Collision(detection_radius=1.0)
    
    # Check collision - should detect collision since distance is less than radius
    result = collision.detect(tank, projectile)
    assert result is True


def test_game_state_update():
    """Test that State can update game state properly."""
    tank = Tank(position=(1.0, 1.0), direction=45.0)
    projectile = Projectile(position=(2.0, 2.0), velocity=(1.0, 1.0))
    collision = Collision(detection_radius=1.0)
    state = State()
    
    # Update the state
    game_state = state.update(tank=tank, projectile=projectile, collision_detector=collision)
    
    # Verify state contains expected keys
    assert 'tank' in game_state
    assert 'projectile' in game_state
    assert 'collision' in game_state
    assert 'game_over' in game_state
    
    # Verify tank data is correct
    assert game_state['tank']['position'] == (1.0, 1.0)
    assert game_state['tank']['direction'] == 45.0
    
    # Verify projectile data is correct
    assert game_state['projectile']['position'] == (2.0, 2.0)
    assert game_state['projectile']['velocity'] == (1.0, 1.0)
    
    # Verify collision was detected
    assert game_state['collision'] is True


def test_game_run():
    """Test that Game.run() executes without errors."""
    game = Game()
    
    # This should not raise any exceptions
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")


def test_protocol_compliance():
    """Test that all required modules are imported and functional."""
    # These imports should not raise ImportError
    from tank_battle_game.game import Game
    from tank_battle_game.tank import Tank
    from tank_battle_game.projectile import Projectile
    from tank_battle_game.collision import Collision
    from tank_battle_game.state import State
    
    # Verify classes can be instantiated
    game = Game()
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify they are of correct types
    assert isinstance(game, Game)
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)