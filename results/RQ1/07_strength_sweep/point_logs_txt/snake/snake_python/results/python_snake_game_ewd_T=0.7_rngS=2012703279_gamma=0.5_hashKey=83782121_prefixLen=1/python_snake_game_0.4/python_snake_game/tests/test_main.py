"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the game can be properly
initialized and that core game mechanics work as expected.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the game can be initialized without errors."""
    # Initialize pygame before creating game instance
    pygame.init()
    
    try:
        # Create a game instance with default settings
        game = Game()
        
        # Verify game properties are set correctly
        assert game.score == 0
        assert game.game_over is False
        
        # Verify game objects are properly created
        assert isinstance(game._snake, Snake)
        assert isinstance(game._food, Food)
        assert isinstance(game._collision, Collision)
        
        # Verify game area is set correctly
        assert game._game_area == (800, 600)
        
    finally:
        # Clean up pygame
        pygame.quit()


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Initialize pygame
    pygame.init()
    
    try:
        # Create a snake at a known position
        initial_pos = (100, 100)
        snake = Snake(initial_position=initial_pos)
        
        # Verify initial state
        assert snake.head == initial_pos
        assert len(snake.segments) == 1
        assert snake.is_alive is True
        
        # Move the snake
        snake.move()
        
        # Verify movement occurred
        expected_head = (120, 100)  # Moving right by 20 pixels (default segment size)
        assert snake.head == expected_head
        
        # Verify segments list was updated
        assert len(snake.segments) == 1
        
    finally:
        pygame.quit()


def test_food_generation():
    """Test food generation functionality."""
    # Initialize pygame
    pygame.init()
    
    try:
        # Create food instance
        food = Food()
        
        # Verify initial state
        assert food.is_eaten is True
        
        # Generate food in a test area
        game_area = (400, 400)
        snake_segments = [(100, 100), (80, 100), (60, 100)]
        
        food.generate_food(game_area, snake_segments)
        
        # Verify food was generated
        assert food.is_eaten is False
        assert isinstance(food.position, tuple)
        assert len(food.position) == 2
        
        # Verify food position is within bounds
        x, y = food.position
        assert 0 <= x < game_area[0]
        assert 0 <= y < game_area[1]
        
        # Verify food is not placed on snake
        assert food.position not in snake_segments
        
    finally:
        pygame.quit()


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Initialize pygame
    pygame.init()
    
    try:
        # Create snake and food for testing
        snake = Snake(initial_position=(100, 100))
        food = Food()
        
        # Generate food at a known position
        food._position = (100, 100)
        food._is_eaten = False
        
        # Test food collision
        collision_result = Collision.check_snake_food_collision(snake, food)
        assert collision_result is True
        
        # Test boundary collision (snake at edge)
        snake_boundary = Snake(initial_position=(0, 100))
        boundaries = (800, 600)
        boundary_collision = Collision.check_snake_boundary_collision(snake_boundary, boundaries)
        assert boundary_collision is True
        
    finally:
        pygame.quit()


def test_game_loop_integration():
    """Test that core game components integrate correctly."""
    # Initialize pygame
    pygame.init()
    
    try:
        # Create game instance
        game = Game(window_width=400, window_height=400)
        
        # Verify initial state
        assert game.score == 0
        assert game.game_over is False
        assert len(game._snake.segments) == 1
        
        # Test that we can get game state
        state = game.get_game_state()
        assert "snake_segments" in state
        assert "food_position" in state
        assert "score" in state
        assert "game_over" in state
        
        # Verify initial food is generated
        assert game._food.is_eaten is False
        
    finally:
        pygame.quit()