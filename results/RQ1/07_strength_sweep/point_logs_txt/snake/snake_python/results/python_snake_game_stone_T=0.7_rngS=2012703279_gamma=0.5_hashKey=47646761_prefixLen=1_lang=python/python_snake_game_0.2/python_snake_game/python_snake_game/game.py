"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple, Optional
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game logic.
    
    This class manages the game state, handles user input, updates
    game objects, and controls the game loop.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 grid_width: int = 40, grid_height: int = 30,
                 segment_size: int = 20) -> None:
        """
        Initialize the game with specified dimensions and settings.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            grid_width: Width of the game grid in segments
            grid_height: Height of the game grid in segments
            segment_size: Size of each grid segment in pixels
        """
        # Screen dimensions
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Grid dimensions
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
        
        # Game objects
        self.snake: Optional[Snake] = None
        self.food: Optional[Food] = None
        self.collision: Optional[Collision] = None
        
        # Game state
        self.running = False
        self.score = 0
        
        # Initialize Pygame display
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
    def _initialize_game_objects(self) -> None:
        """Initialize all game objects."""
        # Create snake at center of screen
        center_x = self.screen_width // 2
        center_y = self.screen_height // 2
        initial_position = (center_x - center_x % self.segment_size,
                           center_y - center_y % self.segment_size)
        
        self.snake = Snake(initial_position, self.segment_size)
        self.food = Food(self.grid_width, self.grid_height, self.segment_size)
        self.collision = Collision(self.grid_width, self.grid_height, 
                                  self.segment_size)
        
    def _handle_input(self) -> None:
        """Handle user input for snake direction changes."""
        keys = pygame.key.get_pressed()
        
        if keys[pygame.K_UP]:
            self.snake.change_direction((0, -1))
        elif keys[pygame.K_DOWN]:
            self.snake.change_direction((0, 1))
        elif keys[pygame.K_LEFT]:
            self.snake.change_direction((-1, 0))
        elif keys[pygame.K_RIGHT]:
            self.snake.change_direction((1, 0))
            
    def _update_game_state(self) -> bool:
        """
        Update the game state for one frame.
        
        Returns:
            True if the game should continue, False if game over
        """
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        if self.collision.check_collision(self.snake, self.food):
            return False  # Game over
            
        # Check if snake ate food
        if self.collision.check_collision_with_food(self.snake, self.food):
            # Grow the snake
            self.snake.grow()
            # Increase score
            self.score += 10
            # Generate new food
            self.food.generate_food()
            
        return True  # Continue game
        
    def _draw_game_objects(self) -> None:
        """Draw all game objects on the screen."""
        # Fill screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.get_all_segments():
            pygame.draw.rect(self.screen, (0, 255, 0),
                            pygame.Rect(segment[0], segment[1],
                                      self.segment_size, self.segment_size))
                            
        # Draw food
        food_pos = self.food.get_position()
        pygame.draw.rect(self.screen, (255, 0, 0),
                        pygame.Rect(food_pos[0], food_pos[1],
                                  self.segment_size, self.segment_size))
                                  
        # Update display
        pygame.display.flip()
        
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game and runs the game loop until
        the game ends.
        """
        # Initialize game objects
        self._initialize_game_objects()
        
        # Set up clock for consistent frame rate
        clock = pygame.time.Clock()
        
        # Main game loop
        self.running = True
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle input
            self._handle_input()
            
            # Update game state
            if not self._update_game_state():
                self.running = False
                
            # Draw everything
            self._draw_game_objects()
            
            # Control frame rate
            clock.tick(10)  # 10 FPS
            
        # Clean up
        pygame.display.quit()
        pygame.quit()