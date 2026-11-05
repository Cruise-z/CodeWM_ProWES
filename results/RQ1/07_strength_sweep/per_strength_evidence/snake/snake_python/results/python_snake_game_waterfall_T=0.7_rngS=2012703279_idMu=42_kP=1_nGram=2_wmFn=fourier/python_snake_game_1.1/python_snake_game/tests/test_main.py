"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and one small core rule work correctly.
It verifies that the game can be initialized and runs without errors,
and that the core collision rule works as expected.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game can be initialized without errors."""
    # Initialize pygame before creating game instance
    pygame.init()
    
    try:
        # Create a game instance with default parameters
        game = Game()
        
        # Verify game attributes are set correctly
        assert game.score == 0
        assert game._screen_width == 800
        assert game._screen_height == 600
        assert game._segment_size == 20
        assert game._snake_speed == 10
        
        # Verify game entities are created
        assert isinstance(game._snake, Snake)
        assert isinstance(game._food, Food)
        
        # Verify game state
        assert not game._game_over
        
    finally:
        # Clean up pygame
        pygame.quit()


def test_collision_detection():
    """Test the core collision detection rule."""
    # Initialize pygame
    pygame.init()
    
    try:
        # Test wall collision
        head_pos = (0, 0)
        result = Collision.check_wall_collision(head_pos, 800, 600, 20)
        assert result is True
        
        # Test no wall collision
        head_pos = (100, 100)
        result = Collision.check_wall_collision(head_pos, 800, 600, 20)
        assert result is False
        
        # Test self collision
        segments = [(100, 100), (80, 100), (60, 100), (100, 100)]  # Head collides with itself
        result = Collision.check_self_collision(segments)
        assert result is True
        
        # Test no self collision
        segments = [(100, 100), (80, 100), (60, 100), (40, 100)]
        result = Collision.check_self_collision(segments)
        assert result is False
        
        # Test food collision
        snake_head = (100, 100)
        food_pos = (100, 100)
        result = Collision.check_food_collision(snake_head, food_pos, 20)
        assert result is True
        
        # Test no food collision
        snake_head = (100, 100)
        food_pos = (120, 120)
        result = Collision.check_food_collision(snake_head, food_pos, 20)
        assert result is False
        
    finally:
        # Clean up pygame
        pygame.quit()


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Initialize pygame
    pygame.init()
    
    try:
        # Create snake at initial position
        snake = Snake(initial_position=(100, 100), initial_direction=(1, 0), segment_size=20)
        
        # Verify initial state
        assert snake.head == (100, 100)
        assert snake.direction == (1, 0)
        assert len(snake.segments) == 1
        
        # Move snake
        snake.move()
        
        # Verify updated position
        assert snake.head == (120, 100)  # Moved right by 20 pixels
        
        # Grow snake
        snake.grow()
        
        # Verify growth
        assert len(snake.segments) == 2
        assert snake.segments[-1] == (100, 100)  # Tail should be at original head position
        
    finally:
        # Clean up pygame
        pygame.quit()


def test_food_generation():
    """Test basic food generation functionality."""
    # Initialize pygame
    pygame.init()
    
    try:
        # Create food
        food = Food(grid_width=40, grid_height=30, segment_size=20)
        
        # Verify initial position
        assert food.position[0] % 20 == 0  # Position should be multiple of segment size
        assert food.position[1] % 20 == 0
        
        # Generate food with snake segments (no collision)
        snake_segments = [(100, 100), (80, 100), (60, 100)]
        food.generate_food(snake_segments)
        
        # Verify new position doesn't collide with snake
        assert food.position not in snake_segments
        
    finally:
        # Clean up pygame
        pygame.quit()