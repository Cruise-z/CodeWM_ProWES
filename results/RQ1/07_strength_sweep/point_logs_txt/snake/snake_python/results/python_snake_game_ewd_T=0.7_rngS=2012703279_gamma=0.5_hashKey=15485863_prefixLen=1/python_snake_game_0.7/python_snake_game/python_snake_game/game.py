"""
Game orchestration module for the Python Snake Game.

This module handles the main game loop, event processing, and coordination
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple, Optional
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game.
    
    This class manages the game state, processes events, updates game objects,
    and handles the main game loop.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 grid_width: int = 40, grid_height: int = 30) -> None:
        """
        Initialize the Game with screen and grid dimensions.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            grid_width: Width of the game grid in segments
            grid_height: Height of the game grid in segments
        """
        # Screen configuration
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = 20  # Size of each grid segment in pixels
        
        # Create Pygame screen
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Create game objects
        initial_snake_pos = (self.screen_width // 2, self.screen_height // 2)
        self.snake = Snake(initial_snake_pos, self.segment_size)
        self.food = Food(grid_width, grid_height, self.segment_size)
        self.collision = Collision(grid_width, grid_height, self.segment_size)
        
        # Game state
        self.running = False
        self.score = 0
        self.clock = pygame.time.Clock()
        
        # Font for score display
        self.font = pygame.font.Font(None, 36)
    
    def handle_events(self) -> None:
        """
        Handle Pygame events including keyboard input and window closing.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
            elif event.type == pygame.KEYDOWN:
                # Handle arrow key inputs for direction changes
                if event.key == pygame.K_UP:
                    self.snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self.snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self.snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self.snake.change_direction((1, 0))
    
    def update(self) -> None:
        """
        Update game state including snake movement and collision checking.
        """
        # Move the snake
        self.snake.move()
        
        # Get current game state for collision detection
        snake_positions = self.snake.get_positions()
        snake_head = self.snake.head
        food_position = self.food.get_position()
        
        # Check for collisions
        collision_results = self.collision.check_collision(
            snake_head, food_position, snake_positions
        )
        
        # Handle food consumption
        if collision_results["food_eaten"]:
            self.snake.grow()
            self.food.generate_food()
            self.score += 10
        
        # Handle wall collision
        if collision_results["wall_collision"]:
            self.running = False
        
        # Handle self collision
        if collision_results["self_collision"]:
            self.running = False
    
    def draw(self) -> None:
        """
        Draw all game elements on the screen.
        """
        # Fill screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.get_positions():
            pygame.draw.rect(
                self.screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )
        
        # Draw food
        food_pos = self.food.get_position()
        pygame.draw.rect(
            self.screen,
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], self.segment_size, self.segment_size)
        )
        
        # Draw score
        score_text = self.font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()
    
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game state, processes events,
        updates game objects, and renders the display until the game ends.
        """
        self.running = True
        
        while self.running:
            self.handle_events()
            self.update()
            self.draw()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS