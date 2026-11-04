"""
Protocol-level test for the Snake Game.

This test ensures basic runtime wiring and validates one small core rule
of the game mechanics. It focuses on the integration between core game
components without relying on the UI layer.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game()
    
    assert game is not None
    assert game._screen_width == 800
    assert game._screen_height == 600
    assert game._grid_width == 40
    assert game._grid_height == 30
    assert game._segment_size == 20
    assert game._game_over == False
    assert game._score == 0


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos)
    
    assert snake.head == initial_pos
    assert snake.direction == (1, 0)  # Starts moving right
    assert len(snake.body) == 1
    assert snake.body[0] == initial_pos


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    food = Food(40, 30)
    
    assert food.position is not None
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2


def test_collision_initialization():
    """Test that the Collision class initializes correctly."""
    collision = Collision(40, 30)
    
    assert collision is not None
    assert collision._grid_width == 40
    assert collision._grid_height == 30


def test_snake_movement():
    """Test that the Snake moves correctly."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos)
    
    # Store initial state
    initial_body = snake.body.copy()
    
    # Move the snake
    snake.move()
    
    # Check that head moved correctly
    expected_head = (120, 100)  # Moved right by segment size (20)
    assert snake.head == expected_head
    
    # Check that body shifted
    assert len(snake.body) == 1
    assert snake.body[0] == expected_head


def test_snake_growth():
    """Test that the Snake grows correctly."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos)
    
    # Store initial state
    initial_length = len(snake.body)
    
    # Grow the snake
    snake.grow()
    
    # Check that snake grew
    assert len(snake.body) == initial_length + 1
    assert snake.body[-1] == initial_pos  # New segment at tail


def test_food_generation_not_colliding():
    """Test that food generation avoids snake body positions."""
    # Create a snake
    snake = Snake((100, 100))
    
    # Create food with snake body
    food = Food(40, 30)
    food._generate_food = MagicMock(return_value=None)
    food._position = (100, 100)  # Position that collides with snake
    
    # Mock the generate_food method to test the logic
    with patch.object(food, '_generate_food') as mock_generate:
        # Simulate multiple calls to generate_food until no collision
        mock_generate.side_effect = [
            (100, 100),  # First collision
            (120, 100),  # Second attempt - no collision
        ]
        
        # Call the actual method
        food.generate_food(snake.body)
        
        # Verify that _generate_food was called twice
        assert mock_generate.call_count == 2


def test_boundary_collision_detection():
    """Test boundary collision detection."""
    collision = Collision(40, 30)
    
    # Test valid position inside boundaries
    valid_pos = (100, 100)
    assert not collision.check_boundary_collision(valid_pos)
    
    # Test position outside boundaries
    invalid_pos = (-10, 100)
    assert collision.check_boundary_collision(invalid_pos)
    
    # Test another invalid position
    invalid_pos = (800, 100)  # Beyond grid width
    assert collision.check_boundary_collision(invalid_pos)


def test_food_collision_detection():
    """Test food collision detection."""
    collision = Collision(40, 30)
    
    # Test collision
    snake_head = (100, 100)
    food_pos = (100, 100)
    assert collision.check_food_collision(snake_head, food_pos)
    
    # Test no collision
    snake_head = (100, 100)
    food_pos = (120, 100)
    assert not collision.check_food_collision(snake_head, food_pos)


def test_self_collision_detection():
    """Test self collision detection."""
    collision = Collision(40, 30)
    
    # Create a snake with body segments
    snake_head = (100, 100)
    snake_body = [(100, 100), (80, 100), (60, 100)]  # Head at position 100,100
    
    # Test collision with itself
    assert collision.check_self_collision(snake_head, snake_body)
    
    # Test no collision (head not in body)
    snake_head = (120, 100)
    assert not collision.check_self_collision(snake_head, snake_body)


def test_game_loop_integration():
    """Test basic game loop integration without UI."""
    # Test that we can instantiate the core classes
    game = Game(screen_width=400, screen_height=300)
    
    # Test that game components are properly initialized
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    
    # Test initial game state
    assert game._game_over == False
    assert game._score == 0
    
    # Test snake movement and update cycle
    initial_head = game._snake.head
    game._update()
    # After update, snake should have moved
    assert game._snake.head != initial_head


def test_direction_change_prevents_reverse():
    """Test that snake cannot reverse direction."""
    snake = Snake((100, 100))
    
    # Initial direction is right (1, 0)
    assert snake.direction == (1, 0)
    
    # Try to reverse direction (should not work)
    snake.change_direction((-1, 0))
    assert snake.direction == (1, 0)  # Should remain unchanged
    
    # Change to up direction (should work)
    snake.change_direction((0, -1))
    assert snake.direction == (0, -1)
    
    # Try to reverse again (should not work)
    snake.change_direction((0, 1))
    assert snake.direction == (0, -1)  # Should remain unchanged