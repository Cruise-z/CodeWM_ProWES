"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation, ensuring compliance with the specified protocol.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    # Initialize pygame before creating game instance
    pygame.init()
    
    try:
        # Create a game instance with default parameters
        game = Game()
        
        # Verify game attributes are set correctly
        assert game.screen_size == (800, 600)
        assert game.grid_size == (40, 30)
        assert game.segment_size == 20  # 800 / 40 = 20
        
        # Verify game entities are created
        assert isinstance(game.snake, Snake)
        assert isinstance(game.food, Food)
        assert game.snake.segment_size == 20
        assert game.food.segment_size == 20
        
        # Verify initial state
        assert game.running is False
        assert game.score == 0
        
    finally:
        # Clean up pygame
        pygame.quit()


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Initialize pygame
    pygame.init()
    
    try:
        # Create a simple snake
        snake = Snake(initial_position=(20, 20), segment_size=20)
        
        # Verify initial state
        assert snake.head == (20, 20)
        assert len(snake.segments) == 1
        
        # Move snake right
        snake.change_direction((1, 0))
        snake.move()
        
        # Verify movement
        assert snake.head == (40, 20)
        assert len(snake.segments) == 1
        
        # Grow snake
        snake.grow()
        assert len(snake.segments) == 2
        assert snake.segments[-1] == (20, 20)  # Tail should be at original head position
        
    finally:
        pygame.quit()


def test_food_generation():
    """Test food generation functionality."""
    # Initialize pygame
    pygame.init()
    
    try:
        # Create a simple snake and food
        snake = Snake(initial_position=(20, 20), segment_size=20)
        food = Food(grid_size=(40, 30), segment_size=20)
        
        # Generate food initially
        food.generate_food(snake.segments)
        
        # Verify food was generated
        assert not food.is_eaten()
        assert food.position[0] % 20 == 0  # Should be aligned to grid
        assert food.position[1] % 20 == 0
        
    finally:
        pygame.quit()


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Initialize pygame
    pygame.init()
    
    try:
        # Create snake and food
        snake = Snake(initial_position=(20, 20), segment_size=20)
        food = Food(grid_size=(40, 30), segment_size=20)
        food.position = (20, 20)  # Place food at snake head
        
        # Test snake-food collision
        collision_result = Collision.check_snake_food_collision(snake, food)
        assert collision_result is True
        
        # Test boundary collision (snake at edge)
        snake_edge = Snake(initial_position=(-20, 20), segment_size=20)  # Head off-screen
        boundary_collision = Collision.check_snake_boundary_collision(snake_edge, (800, 600))
        assert boundary_collision is True
        
    finally:
        pygame.quit()


def test_game_run_wiring():
    """Test that the game can be run without errors (basic wiring)."""
    # This test verifies that the main components work together
    # without throwing exceptions during basic initialization and setup
    
    # Initialize pygame
    pygame.init()
    
    try:
        # Test that we can create a game instance
        game = Game()
        
        # Test that the game has required components
        assert hasattr(game, 'snake')
        assert hasattr(game, 'food')
        assert hasattr(game, 'running')
        assert hasattr(game, 'score')
        
        # Test that collision methods exist
        assert hasattr(Collision, 'check_snake_food_collision')
        assert hasattr(Collision, 'check_snake_boundary_collision')
        assert hasattr(Collision, 'check_snake_self_collision')
        
        # Test that snake methods exist
        assert hasattr(Snake, 'move')
        assert hasattr(Snake, 'grow')
        assert hasattr(Snake, 'change_direction')
        
        # Test that food methods exist
        assert hasattr(Food, 'generate_food')
        assert hasattr(Food, 'is_eaten')
        assert hasattr(Food, 'mark_as_eaten')
        
    finally:
        pygame.quit()