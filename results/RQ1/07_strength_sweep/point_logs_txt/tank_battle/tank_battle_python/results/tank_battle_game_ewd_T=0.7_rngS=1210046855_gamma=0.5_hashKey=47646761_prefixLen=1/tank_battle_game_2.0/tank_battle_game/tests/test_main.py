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
    """Test basic tank movement functionality."""
    tank = Tank(position=(100.0, 100.0), direction=0.0)
    
    # Test initial state
    assert tank.position == (100.0, 100.0)
    assert tank.direction == 0.0
    
    # Test moving forward
    tank.move(forward=True)
    # After moving forward at 0 degrees, should be at (105.0, 100.0)
    # (since speed is 5.0 units per tick)
    expected_x = 100.0 + 5.0  # cos(0) = 1
    expected_y = 100.0 + 0.0  # sin(0) = 0
    assert tank.position[0] == expected_x
    assert tank.position[1] == expected_y
    
    # Test turning
    tank.move(turn_left=True)
    assert tank.direction == 350.0  # 0 - 10 = -10, normalized to 350
    
    tank.move(turn_right=True)
    assert tank.direction == 0.0  # 350 + 10 = 360, normalized to 0


def test_projectile_movement():
    """Test basic projectile movement functionality."""
    projectile = Projectile(position=(0.0, 0.0), direction=0.0, speed=10.0)
    
    # Test initial state
    assert projectile.position == (0.0, 0.0)
    assert projectile.direction == 0.0
    assert projectile.active is True
    
    # Test movement
    projectile.move()
    # After one move at 0 degrees and speed 10.0, should be at (10.0, 0.0)
    expected_x = 0.0 + 10.0  # cos(0) = 1
    expected_y = 0.0 + 0.0   # sin(0) = 0
    assert projectile.position[0] == expected_x
    assert projectile.position[1] == expected_y


def test_collision_detection():
    """Test basic collision detection functionality."""
    collision = Collision()
    
    # Test collision detection with no projectiles
    tank_pos = (0.0, 0.0)
    proj_positions = []
    proj_active = []
    
    hits = collision.detect(tank_pos, proj_positions, proj_active)
    assert hits == []
    
    # Test collision detection with one projectile
    tank_pos = (0.0, 0.0)
    proj_positions = [(15.0, 0.0)]  # Within collision range of 20 units
    proj_active = [True]
    
    hits = collision.detect(tank_pos, proj_positions, proj_active)
    assert hits == [True]  # Should hit since distance is 15 units < 20
    
    # Test non-collision
    proj_positions = [(25.0, 0.0)]  # Outside collision range
    hits = collision.detect(tank_pos, proj_positions, proj_active)
    assert hits == [False]  # Should not hit since distance is 25 units > 20


def test_game_state_update():
    """Test basic game state update functionality."""
    state = State()
    
    # Test initial state
    assert state.get_score() == 0
    assert state.get_round_number() == 1
    assert state.is_game_over() is False
    
    # Test score update
    state.update(None, [], [True])  # Simulate one hit
    assert state.get_score() == 10
    
    # Test round number update
    assert state.get_round_number() == 2
    
    # Test reset
    state.reset()
    assert state.get_score() == 0
    assert state.get_round_number() == 1
    assert state.is_game_over() is False


def test_runtime_wiring():
    """Test that all components can work together in a minimal game cycle."""
    game = Game()
    
    # Verify all components are properly wired
    assert game._tank is not None
    assert game._projectile is not None
    assert game._collision is not None
    assert game._state is not None
    
    # Test that we can call methods without errors
    # This simulates what happens in the run() method
    game._state.update()  # This should not raise an exception
    
    # Test tank movement
    game._tank.move()
    
    # Test projectile movement
    game._projectile.move()
    
    # Test collision detection (with empty data)
    hits = game._collision.detect((0, 0), [], [])
    assert hits == []
    
    # Test state update with empty data
    game._state.update(None, [], [])