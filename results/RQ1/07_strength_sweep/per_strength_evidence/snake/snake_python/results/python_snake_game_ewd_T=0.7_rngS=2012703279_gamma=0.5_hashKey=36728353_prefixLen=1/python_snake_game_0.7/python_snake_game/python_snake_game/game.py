"""
Game orchestration module for the Python Snake Game.

This module handles the main game loop, event processing, and coordination
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple, Optional
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game logic.
    
    This class manages the game state, processes user input, updates game objects,
    and handles the main game loop.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 grid_size: int = 20, fps: int = 10) -> None:
        """
        Initialize the Game with specified parameters.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            grid_size: Size of each grid cell in pixels
            fps: Frames per second for game update rate
        """
        # Game configuration
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.grid_size = grid_size
        self.fps = fps
        
        # Game objects
        self.snake = Snake(segment_size=grid_size)
        self.food = Food(grid_size=grid_size, screen_width=screen_width,
                         screen_height=screen_height)
        self.collision = Collision(screen_width=screen_width,
                                  screen_height=screen_height,
                                  grid_size=grid_size)
        
        # Game state
        self.running = False
        self.score = 0
        
        # Pygame setup
        pygame.init()
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        self.clock = pygame.time.Clock()
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the game result ("quit" or "game_over")
        """
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    return "quit"
                
                if event.type == pygame.KEYDOWN:
                    self._handle_keydown(event.key)
            
            # Update game state
            self._update()
            
            # Render the game
            self._render()
            
            # Control game speed
            self.clock.tick(self.fps)
        
        return "game_over"
    
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for snake direction changes.
        
        Args:
            key: The pressed key code
        """
        # Define direction mappings
        directions = {
            pygame.K_UP: (0, -self.grid_size),
            pygame.K_DOWN: (0, self.grid_size),
            pygame.K_LEFT: (-self.grid_size, 0),
            pygame.K_RIGHT: (self.grid_size, 0)
        }
        
        # Change direction if valid key is pressed
        if key in directions:
            self.snake.change_direction(directions[key])
    
    def _update(self) -> None:
        """
        Update the game state for one frame.
        """
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        head_position = self.snake.get_head_position()
        body_positions = self.snake.get_body_positions()
        
        # Check boundary collision
        if self.collision.check_boundary_collision(head_position):
            self.running = False
            return
        
        # Check self collision
        if self.collision.check_self_collision(head_position, body_positions):
            self.running = False
            return
        
        # Check food collision
        if self.collision.check_food_collision(head_position,
                                              self.food.get_position()):
            # Grow the snake
            self.snake.grow()
            
            # Increase score
            self.score += 1
            
            # Generate new food
            self.food.generate_food()
    
    def _render(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Fill screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.get_all_positions():
            pygame.draw.rect(self.screen, (0, 255, 0),
                            pygame.Rect(segment[0], segment[1],
                                      self.grid_size, self.grid_size))
        
        # Draw food
        food_pos = self.food.get_position()
        pygame.draw.rect(self.screen, (255, 0, 0),
                        pygame.Rect(food_pos[0], food_pos[1],
                                  self.grid_size, self.grid_size))
        
        # Update display
        pygame.display.flip()