"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    game = Game()
    
    assert game is not None
    assert hasattr(game, '_screen_width')
    assert hasattr(game, '_screen_height')
    assert hasattr(game, '_grid_size')
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_game_over')
    assert hasattr(game, '_score')


def test_snake_initialization():
    """Test that the Snake class can be initialized properly."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos, 3)
    
    assert snake is not None
    assert snake.head == initial_pos
    assert len(snake.body) == 3
    assert snake._direction == (1, 0)  # Default direction is right


def test_food_initialization():
    """Test that the Food class can be initialized properly."""
    food = Food(800, 600, 20)
    
    assert food is not None
    assert hasattr(food, '_screen_width')
    assert hasattr(food, '_screen_height')
    assert hasattr(food, '_grid_size')
    assert hasattr(food, '_position')


def test_collision_with_walls():
    """Test wall collision detection."""
    # Test collision with left wall
    result = Collision.check_collision_with_walls((-1, 100), 800, 600, 20)
    assert result is True
    
    # Test collision with top wall
    result = Collision.check_collision_with_walls((100, -1), 800, 600, 20)
    assert result is True
    
    # Test collision with right wall
    result = Collision.check_collision_with_walls((800, 100), 800, 600, 20)
    assert result is True
    
    # Test collision with bottom wall
    result = Collision.check_collision_with_walls((100, 600), 800, 600, 20)
    assert result is True
    
    # Test no collision
    result = Collision.check_collision_with_walls((100, 100), 800, 600, 20)
    assert result is False


def test_collision_with_food():
    """Test food collision detection."""
    snake_head = (100, 100)
    food_position = (100, 100)
    
    result = Collision.check_collision_with_food(snake_head, food_position)
    assert result is True
    
    # Test no collision
    food_position = (120, 100)
    result = Collision.check_collision_with_food(snake_head, food_position)
    assert result is False


def test_collision_with_self():
    """Test self collision detection."""
    # Test with self collision
    body = [(100, 100), (80, 100), (60, 100), (100, 100)]
    result = Collision.check_collision_with_self(body)
    assert result is True
    
    # Test with no collision
    body = [(100, 100), (80, 100), (60, 100), (40, 100)]
    result = Collision.check_collision_with_self(body)
    assert result is False


def test_snake_movement():
    """Test snake movement logic."""
    snake = Snake((100, 100), 3)
    
    # Store initial state
    initial_body = snake.body.copy()
    
    # Move the snake
    snake.move()
    
    # Check that the body has moved
    assert len(snake.body) == 3
    assert snake.head == (120, 100)  # Should have moved right by grid_size


def test_snake_growth():
    """Test snake growth logic."""
    snake = Snake((100, 100), 3)
    
    # Store initial length
    initial_length = len(snake.body)
    
    # Grow the snake
    snake.grow()
    
    # Check that the body has grown
    assert len(snake.body) == initial_length + 1
    assert snake.body[-1] == snake.body[-2]  # Last segment should be duplicate of second-to-last


def test_food_generation():
    """Test food generation logic."""
    food = Food(800, 600, 20)
    initial_position = food.position
    
    # Generate new food
    food._generate_food()
    
    # Check that position has changed
    assert food.position != initial_position


def test_game_run():
    """Test that the game can run without errors."""
    # Initialize pygame
    pygame.init()
    
    try:
        # Create a minimal game instance
        game = Game(800, 600, 20)
        
        # Try to run the game for a short time
        # We won't actually run the full loop, just check the method exists
        assert callable(getattr(game, 'run_game'))
        
        # Check that the method returns a string
        result = game.run_game()
        assert isinstance(result, str)
        
    finally:
        pygame.quit()