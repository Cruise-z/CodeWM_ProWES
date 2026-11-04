"""
Protocol-level test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the protocol.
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
    assert isinstance(game, Game)


def test_tank_initialization():
    """Test that the Tank class can be initialized without errors."""
    tank = Tank()
    assert isinstance(tank, Tank)


def test_projectile_initialization():
    """Test that the Projectile class can be initialized without errors."""
    projectile = Projectile()
    assert isinstance(projectile, Projectile)


def test_collision_initialization():
    """Test that the Collision class can be initialized without errors."""
    collision = Collision()
    assert isinstance(collision, Collision)


def test_state_initialization():
    """Test that the State class can be initialized without errors."""
    state = State()
    assert isinstance(state, State)


def test_game_run_method():
    """Test that the Game.run() method executes without errors."""
    game = Game()
    result = game.run()
    assert result == "Game is running"


def test_tank_move_method():
    """Test that the Tank.move() method executes without errors."""
    tank = Tank()
    tank.move()


def test_tank_fire_method():
    """Test that the Tank.fire() method executes without errors."""
    tank = Tank()
    tank.fire()


def test_projectile_move_method():
    """Test that the Projectile.move() method executes without errors."""
    projectile = Projectile()
    projectile.move()


def test_projectile_interact_method():
    """Test that the Projectile.interact() method executes without errors."""
    projectile = Projectile()
    projectile.interact()


def test_collision_detect_method():
    """Test that the Collision.detect() method executes without errors."""
    collision = Collision()
    result = collision.detect()
    assert isinstance(result, bool)


def test_state_update_method():
    """Test that the State.update() method executes without errors."""
    state = State()
    state.update()


def test_state_get_state_method():
    """Test that the State.get_state() method returns a dictionary."""
    state = State()
    game_state = state.get_state()
    assert isinstance(game_state, dict)


def test_state_set_state_method():
    """Test that the State.set_state() method correctly updates the state."""
    state = State()
    initial_state = state.get_state()
    
    new_state = {"player_score": 100, "game_status": "ended"}
    state.set_state(new_state)
    
    updated_state = state.get_state()
    assert updated_state["player_score"] == 100
    assert updated_state["game_status"] == "ended"
    assert updated_state["player_health"] == initial_state["player_health"]


def test_state_increment_player_score():
    """Test that the State.increment_player_score() method works correctly."""
    state = State()
    initial_score = state.get_state()["player_score"]
    
    state.increment_player_score(50)
    
    updated_score = state.get_state()["player_score"]
    assert updated_score == initial_score + 50


def test_state_decrement_player_health():
    """Test that the State.decrement_player_health() method works correctly."""
    state = State()
    initial_health = state.get_state()["player_health"]
    
    state.decrement_player_health(25)
    
    updated_health = state.get_state()["player_health"]
    assert updated_health == initial_health - 25


def test_state_increment_round():
    """Test that the State.increment_round() method works correctly."""
    state = State()
    initial_round = state.get_state()["round_number"]
    
    state.increment_round()
    
    updated_round = state.get_state()["round_number"]
    assert updated_round == initial_round + 1


def test_runtime_wiring():
    """Test basic runtime wiring between all components."""
    # This test ensures that all components can work together
    game = Game()
    
    # Verify all components are properly instantiated
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)
    
    # Verify that the game can run without exceptions
    result = game.run()
    assert result == "Game is running"