"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and core game rules work correctly.
It focuses on the integration between the main components without UI dependencies.
"""

import pytest
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game object initializes correctly."""
    game = Game()
    assert game is not None
    assert isinstance(game, Game)


def test_snake_initialization():
    """Test that the Snake object initializes with correct default values."""
    snake = Snake()
    assert snake is not None
    assert isinstance(snake, Snake)
    # Default snake should have 3 segments
    assert len(snake.segments) == 3
    # Default direction should be right (1, 0)
    assert snake._direction == (1, 0)


def test_food_initialization():
    """Test that the Food object initializes with correct default values."""
    food = Food()
    assert food is not None
    assert isinstance(food, Food)
    # Food position should be set during initialization
    assert food.position is not None


def test_collision_detection():
    """Test collision detection logic."""
    # Create a snake at position (5, 10)
    snake = Snake([(5, 10)])
    # Create food at the same position
    food = Food()
    food._position = (5, 10)
    
    # Collision should occur when snake head meets food
    assert Collision.check_collision(snake, food) == True
    
    # Create food at different position
    food._position = (0, 0)
    # No collision should occur
    assert Collision.check_collision(snake, food) == False


def test_game_update():
    """Test that the game update method works correctly."""
    game = Game()
    # Initial state should be valid
    assert game.update() == "success"
    
    # Check that snake moved
    initial_segments = game.get_game_state()["snake_segments"]
    game.update()
    updated_segments = game.get_game_state()["snake_segments"]
    
    # Segments should have changed (snake moved)
    assert initial_segments != updated_segments


def test_snake_movement():
    """Test that snake movement logic works correctly."""
    snake = Snake([(5, 10), (4, 10), (3, 10)])  # Horizontal snake
    
    # Store initial head position
    initial_head = snake.head
    
    # Move snake
    status = snake.move()
    assert status == "success"
    
    # Head should have moved one step to the right (default direction)
    new_head = snake.head
    assert new_head == (initial_head[0] + 1, initial_head[1])


def test_snake_growth():
    """Test that snake growth logic works correctly."""
    snake = Snake([(5, 10), (4, 10), (3, 10)])  # Horizontal snake
    
    # Store initial segments count
    initial_count = len(snake.segments)
    
    # Grow snake
    status = snake.grow()
    assert status == "success"
    
    # Segment count should increase by 1
    new_count = len(snake.segments)
    assert new_count == initial_count + 1


def test_snake_direction_change():
    """Test that snake direction changing logic works correctly."""
    snake = Snake()
    
    # Store initial direction
    initial_direction = snake._direction
    
    # Change direction to up
    status = snake.change_direction((0, -1))
    assert status == "success"
    
    # Direction should have changed
    assert snake._direction != initial_direction
    assert snake._direction == (0, -1)


def test_game_state():
    """Test that game state retrieval works correctly."""
    game = Game()
    
    # Get initial game state
    state = game.get_game_state()
    
    # State should contain expected keys
    assert "snake_segments" in state
    assert "food_position" in state
    assert "game_over" in state
    
    # Check types
    assert isinstance(state["snake_segments"], list)
    assert isinstance(state["food_position"], tuple)
    assert isinstance(state["game_over"], bool)


def test_runtime_wiring():
    """Test that all components can be imported and used together."""
    # This test ensures all imports work as expected
    # and that components interact properly at a high level
    
    # Import all components
    from python_snake_game.game import Game
    from python_snake_game.snake import Snake
    from python_snake_game.food import Food
    from python_snake_game.collision import Collision
    
    # Create instances
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Verify they are all created correctly
    assert game is not None
    assert snake is not None
    assert food is not None
    assert collision is not None
    
    # Test basic interaction
    assert Collision.check_collision(snake, food) == False
    assert game.update() == "success"