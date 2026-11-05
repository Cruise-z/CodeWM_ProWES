"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and manages the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Orchestrates the main game loop and manages game state."""
    
    def __init__(self, 
                 screen_width: int = 800, 
                 screen_height: int = 600,
                 grid_width: int = 20,
                 grid_height: int = 15,
                 segment_size: int = 20) -> None:
        """
        Initialize the Game with its parameters.
        
        Args:
            screen_width: Width of the game window in pixels
            screen_height: Height of the game window in pixels
            grid_width: Width of the game grid in segments
            grid_height: Height of the game grid in segments
            segment_size: Size of each grid segment in pixels
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
        
        # Initialize game components
        self.snake = Snake(
            initial_position=(grid_width * segment_size // 2, 
                             grid_height * segment_size // 2),
            segment_size=segment_size
        )
        self.food = Food(grid_width, grid_height, segment_size)
        self.collision = Collision(grid_width, grid_height, segment_size)
        
        # Game state
        self.running = False
        self.score = 0
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Sets up the Pygame window and manages the game execution cycle.
        Handles events, updates game state, and renders the display.
        
        Returns:
            A string indicating the game result ("quit", "game_over")
        """
        # Initialize Pygame
        pygame.init()
        
        # Set up the display
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Set up the clock for consistent frame rate
        clock = pygame.time.Clock()
        
        # Set initial game state
        self.running = True
        font = pygame.font.Font(None, 36)
        
        # Main game loop
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    return "quit"
                
                # Handle key presses for direction changes
                if event.type == pygame.KEYDOWN:
                    if event.key == pygame.K_UP and self.snake.direction != (0, 1):
                        self.snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN and self.snake.direction != (0, -1):
                        self.snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT and self.snake.direction != (1, 0):
                        self.snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT and self.snake.direction != (-1, 0):
                        self.snake.change_direction((1, 0))
            
            # Update game state
            self.snake.move()
            
            # Check for collisions
            collision_result = self.collision.check_collision(self.snake, self.food)
            
            # Handle collision results
            if collision_result == "food":
                # Snake ate food
                self.snake.grow()
                self.food.generate_food()
                self.score += 1
            elif collision_result in ["boundary", "self"]:
                # Game over conditions
                self.running = False
                return "game_over"
            
            # Render everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw snake
            for segment in self.snake.get_all_segments():
                pygame.draw.rect(screen, (0, 255, 0), 
                                pygame.Rect(segment[0], segment[1], 
                                           self.segment_size, self.segment_size))
            
            # Draw food
            food_pos = self.food.get_position()
            pygame.draw.rect(screen, (255, 0, 0), 
                            pygame.Rect(food_pos[0], food_pos[1], 
                                       self.segment_size, self.segment_size))
            
            # Draw score
            score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
            screen.blit(score_text, (10, 10))
            
            # Update display
            pygame.display.flip()
            
            # Control game speed
            clock.tick(10)  # 10 FPS
        
        # Clean up
        pygame.quit()
        return "quit"