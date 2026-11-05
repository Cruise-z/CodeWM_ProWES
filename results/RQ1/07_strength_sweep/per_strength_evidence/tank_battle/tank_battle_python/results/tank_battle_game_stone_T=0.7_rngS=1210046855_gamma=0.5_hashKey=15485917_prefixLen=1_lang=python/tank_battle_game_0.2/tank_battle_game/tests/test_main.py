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
    """Test that the Game class can be initialized successfully."""
    game = Game()
    assert game is not None
    assert isinstance(game, Game)


def test_tank_initialization():
    """Test that the Tank class can be initialized successfully."""
    tank = Tank()
    assert tank is not None
    assert isinstance(tank, Tank)


def test_projectile_initialization():
    """Test that the Projectile class can be initialized successfully."""
    projectile = Projectile()
    assert projectile is not None
    assert isinstance(projectile, Projectile)


def test_collision_initialization():
    """Test that the Collision class can be initialized successfully."""
    collision = Collision()
    assert collision is not None
    assert isinstance(collision, Collision)


def test_state_initialization():
    """Test that the State class can be initialized successfully."""
    state = State()
    assert state is not None
    assert isinstance(state, State)


def test_game_components_exist():
    """Test that Game contains all expected components."""
    game = Game()
    
    # Check that all required components are present
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Check that components are of correct types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_core_rule_basic_functionality():
    """Test one small core rule: collision detection returns a boolean."""
    collision = Collision()
    result = collision.detect()
    
    # The detect method should return a boolean value
    assert isinstance(result, bool)


def test_tank_movement_and_firing():
    """Test that tank can move and fire."""
    tank = Tank()
    
    # Test movement
    tank.move()
    
    # Test firing
    fire_result = tank.fire()
    
    # Fire should return a boolean
    assert isinstance(fire_result, bool)


def test_projectile_movement_and_interaction():
    """Test that projectile can move and interact."""
    projectile = Projectile()
    
    # Test movement
    projectile.move()
    
    # Test interaction
    interact_result = projectile.interact()
    
    # Interaction should return a boolean
    assert isinstance(interact_result, bool)


def test_state_management():
    """Test basic state management functionality."""
    state = State()
    
    # Test getting initial state
    initial_state = state.get_state()
    assert isinstance(initial_state, dict)
    assert "score" in initial_state
    assert "health" in initial_state
    assert "level" in initial_state
    assert "game_over" in initial_state
    assert "winner" in initial_state
    
    # Test updating score
    original_score = initial_state["score"]
    state.increment_score(10)
    updated_state = state.get_state()
    assert updated_state["score"] == original_score + 10
    
    # Test updating health
    original_health = updated_state["health"]
    state.update_health(-20)
    updated_state = state.get_state()
    assert updated_state["health"] == original_health - 20
    
    # Test setting game over
    state.set_game_over(True)
    updated_state = state.get_state()
    assert updated_state["game_over"] is True
    
    # Test setting winner
    state.set_winner("Player1")
    updated_state = state.get_state()
    assert updated_state["winner"] == "Player1"