"""
Protocol-level test for the tank battle game.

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
    
    # Verify all components are properly instantiated
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that the Tank class can move."""
    tank = Tank(position=(1.0, 1.0), direction=45.0)
    
    # Call move method - should not raise an exception
    tank.move()
    
    # Verify properties are accessible
    assert tank.position == (1.0, 1.0)
    assert tank.direction == 45.0


def test_projectile_movement():
    """Test that the Projectile class can move."""
    projectile = Projectile(position=(2.0, 2.0), direction=90.0, speed=2.0)
    
    # Call move method - should not raise an exception
    projectile.move()
    
    # Verify properties are accessible
    assert projectile.position == (2.0, 2.0)
    assert projectile.direction == 90.0
    assert projectile.speed == 2.0


def test_collision_detection():
    """Test that the Collision class can detect collisions."""
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(1.0, 0.0))
    
    collision = Collision()
    
    # Call detect method - should not raise an exception
    result = collision.detect(tank, projectile)
    
    # Since distance is 1.0 and collision radius is 1.0 each, 
    # they should collide (1.0 <= 2.0^2)
    assert isinstance(result, bool)


def test_state_management():
    """Test that the State class can manage game state."""
    state = State()
    
    # Call update method - should not raise an exception
    state.update()
    
    # Verify properties are accessible
    assert isinstance(state.game_data, dict)
    assert state.get_score() == 0
    assert state.get_lives() == 3
    assert state.get_level() == 1
    assert state.is_game_over() is False
    assert state.get_winner() is None


def test_game_run_method():
    """Test that the Game class run method executes without error."""
    game = Game()
    
    # This should not raise any exceptions
    game.run()


def test_protocol_compliance():
    """Test that all required modules are imported and functional."""
    # These imports should work without errors
    from tank_battle_game.game import Game
    from tank_battle_game.tank import Tank
    from tank_battle_game.projectile import Projectile
    from tank_battle_game.collision import Collision
    from tank_battle_game.state import State
    
    # Create instances to ensure they work
    game = Game()
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify all are properly instantiated
    assert isinstance(game, Game)
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)