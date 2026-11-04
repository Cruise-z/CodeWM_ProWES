"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and one small core rule work correctly.
It verifies that the game can be initialized and run without errors,
and that the core game logic functions as expected.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the game can be initialized without errors."""
    # Initialize pygame
    pygame.init()
    
    try:
        # Create a game instance with default parameters
        game = Game()
        
        # Verify game attributes are set correctly
        assert game.screen_width == 800
        assert game.screen_height == 600
        assert game.segment_size == 20
        assert game.score == 0
        assert game.game_over is False
        
        # Verify game entities are created
        assert isinstance(game.snake, Snake)
        assert isinstance(game.food, Food)
        assert game.snake.segment_size == 20
        assert game.food.segment_size == 20
        
        # Verify snake starts with correct initial position
        expected_initial_position = (400, 300)
        assert game.snake.head == expected_initial_position
        
        # Verify food is generated
        assert game.food.position is not None
        
    finally:
        # Quit pygame
        pygame.quit()


def test_core_game_logic():
    """Test one small core rule: snake movement and collision detection."""
    # Initialize pygame
    pygame.init()
    
    try:
        # Create a simple game instance for testing
        game = Game(screen_width=400, screen_height=400, segment_size=20)
        
        # Test snake movement
        original_head = game.snake.head
        game.snake.move()
        new_head = game.snake.head
        
        # Head should have moved in the current direction (right by default)
        expected_new_head = (original_head[0] + 20, original_head[1])
        assert new_head == expected_new_head
        
        # Test direction change
        game.snake.change_direction((0, -1))  # Change to up
        game.snake.move()
        up_head = game.snake.head
        expected_up_head = (expected_new_head[0], expected_new_head[1] - 20)
        assert up_head == expected_up_head
        
        # Test collision with walls (boundary test)
        # Move snake to edge of screen to trigger wall collision
        # This requires manipulating snake position directly for this test
        # Set snake to be at the boundary (but not beyond)
        game.snake._segments = [(380, 0)]  # Near right boundary
        
        # Check that wall collision is detected properly
        head_pos = game.snake.head
        collision_result = Collision.check_collision_with_walls(
            head_pos, 
            game.screen_width, 
            game.screen_height, 
            game.segment_size
        )
        assert collision_result is False  # Should not collide with walls at this position
        
        # Test collision with self (simple case)
        # Create a scenario where snake head touches body
        game.snake._segments = [(100, 100), (120, 100), (100, 100)]  # Head touching body
        
        # Check that self collision is detected
        self_collision_result = Collision.check_collision_with_self(game.snake.segments)
        assert self_collision_result is True
        
    finally:
        # Quit pygame
        pygame.quit()


def test_food_generation():
    """Test that food generation works correctly."""
    # Initialize pygame
    pygame.init()
    
    try:
        # Create a simple game instance for testing
        game = Game(screen_width=400, screen_height=400, segment_size=20)
        
        # Store initial food position
        initial_position = game.food.position
        
        # Generate new food
        game.food.generate_food()
        
        # New position should be different from initial
        # (very unlikely but possible - just checking it doesn't crash)
        assert game.food.position is not None
        
        # Test food-eating logic
        # Place food at same position as snake head
        snake_head = game.snake.head
        game.food._position = snake_head
        
        # Check if food is eaten
        eaten = game.food.check_eaten_by_snake(snake_head)
        assert eaten is True
        
        # Check that snake grows when food is eaten
        initial_length = len(game.snake.segments)
        game.snake.grow()
        new_length = len(game.snake.segments)
        assert new_length == initial_length + 1
        
    finally:
        # Quit pygame
        pygame.quit()


def test_runtime_wiring():
    """Test that the main components are wired correctly."""
    # Initialize pygame
    pygame.init()
    
    try:
        # Test that we can create all required classes
        snake = Snake((100, 100), 20)
        food = Food(20, 20, 20)
        collision = Collision()
        
        # Verify they are instantiable
        assert isinstance(snake, Snake)
        assert isinstance(food, Food)
        assert isinstance(collision, Collision)
        
        # Test that the game can be instantiated
        game = Game()
        assert isinstance(game, Game)
        
        # Test that the game's components are accessible
        assert hasattr(game, 'snake')
        assert hasattr(game, 'food')
        assert hasattr(game, 'score')
        assert hasattr(game, 'game_over')
        
    finally:
        # Quit pygame
        pygame.quit()