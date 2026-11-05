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
    # Initialize Pygame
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
        
        # Verify game objects are created
        assert isinstance(game.snake, Snake)
        assert isinstance(game.food, Food)
        
        # Verify snake initial state
        assert game.snake.length == 1
        assert game.snake.direction == (1, 0)  # Moving right initially
        
        # Verify food initial state
        food_pos = game.food.get_position()
        assert isinstance(food_pos, tuple)
        assert len(food_pos) == 2
        
        # Verify collision detection works
        assert hasattr(Collision, 'check_wall_collision')
        assert hasattr(Collision, 'check_self_collision')
        assert hasattr(Collision, 'check_food_collision')
        
    finally:
        pygame.quit()


def test_basic_game_loop():
    """Test basic game loop functionality with minimal interactions."""
    # Initialize Pygame
    pygame.init()
    
    try:
        # Create a simple game instance
        game = Game(
            screen_width=400,
            screen_height=300,
            segment_size=20,
            initial_snake_position=(200, 150)
        )
        
        # Test that the game can run its update cycle
        game.update()
        
        # Verify game state remains consistent
        assert game.score == 0  # No food eaten yet
        assert game.game_over is False  # Game should continue
        
        # Test snake movement
        initial_head = game.snake.head
        game.snake.move()
        new_head = game.snake.head
        
        # Head should have moved in the current direction (right)
        assert new_head[0] == initial_head[0] + game.segment_size
        assert new_head[1] == initial_head[1]
        
        # Test food generation
        original_food_pos = game.food.get_position()
        game.food.generate_food()
        new_food_pos = game.food.get_position()
        
        # Food position should have changed
        assert new_food_pos != original_food_pos
        
    finally:
        pygame.quit()


def test_collision_detection():
    """Test core collision detection logic."""
    # Initialize Pygame
    pygame.init()
    
    try:
        # Create a simple game instance
        game = Game(
            screen_width=400,
            screen_height=300,
            segment_size=20,
            initial_snake_position=(100, 100)
        )
        
        # Test wall collision detection (snake at boundary)
        wall_collision = Collision.check_wall_collision(
            snake_head=(0, 100),
            screen_width=400,
            screen_height=300,
            segment_size=20
        )
        assert wall_collision is True
        
        # Test wall collision detection (snake inside boundary)
        wall_collision = Collision.check_wall_collision(
            snake_head=(100, 100),
            screen_width=400,
            screen_height=300,
            segment_size=20
        )
        assert wall_collision is False
        
        # Test food collision detection (snake at food position)
        game.food.position = (100, 100)
        food_collision = Collision.check_food_collision(
            snake_head=(100, 100),
            food_position=(100, 100)
        )
        assert food_collision is True
        
        # Test food collision detection (snake not at food position)
        food_collision = Collision.check_food_collision(
            snake_head=(80, 100),
            food_position=(100, 100)
        )
        assert food_collision is False
        
        # Test self collision detection (snake with no body segments)
        self_collision = Collision.check_self_collision(
            snake_segments=[(100, 100)],
            segment_size=20
        )
        assert self_collision is False
        
        # Test self collision detection (snake with one segment)
        self_collision = Collision.check_self_collision(
            snake_segments=[(100, 100), (80, 100)],
            segment_size=20
        )
        assert self_collision is False
        
        # Test self collision detection (snake with self collision)
        self_collision = Collision.check_self_collision(
            snake_segments=[(100, 100), (80, 100), (100, 100)],
            segment_size=20
        )
        assert self_collision is True
        
    finally:
        pygame.quit()