"""
Game orchestration module for the Python Snake Game.

This module manages the overall game lifecycle, including the game loop,
event handling, rendering, and coordinating between game components.
"""

import pygame
from typing import Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Orchestrates the overall game flow and manages game components.
    
    This class handles the main game loop, event processing, rendering,
    and coordination between the snake, food, and collision detection systems.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 grid_width: int = 40, grid_height: int = 30,
                 segment_size: int = 20) -> None:
        """
        Initialize the game with specified dimensions and settings.
        
        Args:
            screen_width: Width of the game window in pixels
            screen_height: Height of the game window in pixels
            grid_width: Width of the game grid in segments
            grid_height: Height of the game grid in segments
            segment_size: Size of each grid segment in pixels
        """
        # Game window settings
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
        
        # Initialize Pygame
        pygame.init()
        
        # Create game window
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Game clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Game state
        self.running = False
        
        # Initialize game components
        self.snake = Snake(
            initial_position=(grid_width // 2 * segment_size, 
                            grid_height // 2 * segment_size),
            segment_size=segment_size
        )
        self.food = Food(grid_width, grid_height, segment_size)
        
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method handles game initialization, event processing,
        game updates, and rendering until the game is exited.
        """
        self.running = True
        
        while self.running:
            # Handle events
            self._handle_events()
            
            # Update game state
            self._update()
            
            # Render the game
            self._render()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS
            
        # Clean up resources
        pygame.quit()
        
    def _handle_events(self) -> None:
        """
        Process pygame events such as keyboard input and window closing.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
            elif event.type == pygame.KEYDOWN:
                # Handle arrow key inputs for snake direction
                if event.key == pygame.K_UP:
                    self.snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self.snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self.snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self.snake.change_direction((1, 0))
                    
    def _update(self) -> None:
        """
        Update the game state including snake movement and collision checking.
        """
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        # Food collision
        if Collision.check_snake_food_collision(self.snake, self.food):
            # Grow the snake
            self.snake.grow()
            # Generate new food
            self.food.generate_food()
            
        # Boundary collision
        if Collision.check_snake_boundary_collision(
            self.snake, self.grid_width, self.grid_height, self.segment_size
        ):
            self.running = False
            
        # Self collision
        if Collision.check_snake_self_collision(self.snake):
            self.running = False
            
    def _render(self) -> None:
        """
        Render the game elements to the screen.
        """
        # Fill the screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw the snake
        for position in self.snake.get_body_positions():
            pygame.draw.rect(
                self.screen,
                (0, 255, 0),  # Green color
                pygame.Rect(position[0], position[1], 
                           self.segment_size, self.segment_size)
            )
            
        # Draw the food
        food_pos = self.food.get_position()
        pygame.draw.rect(
            self.screen,
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], 
                       self.segment_size, self.segment_size)
        )
        
        # Update the display
        pygame.display.flip()