"""
Game orchestration module for the Snake Game.

This module implements the main game loop and handles the coordination
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake Game.
    
    This class manages the game lifecycle, including initialization,
    event handling, game updates, and rendering.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 grid_width: int = 40, grid_height: int = 30,
                 segment_size: int = 20) -> None:
        """
        Initialize the Game with specified screen and grid parameters.
        
        Args:
            screen_width: Width of the game window in pixels
            screen_height: Height of the game window in pixels
            grid_width: Number of segments horizontally in the game grid
            grid_height: Number of segments vertically in the game grid
            segment_size: Size of each grid segment in pixels
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
        
        # Initialize Pygame display
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Snake Game")
        
        # Initialize game objects
        initial_snake_pos = (grid_width // 2 * segment_size,
                           grid_height // 2 * segment_size)
        self.snake = Snake(initial_snake_pos, segment_size)
        self.food = Food(grid_width, grid_height, segment_size)
        self.collision = Collision(grid_width, grid_height, segment_size)
        
        # Game state
        self.clock = pygame.time.Clock()
        self.running = False
        self.score = 0
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Handles events, updates game state, and renders the display.
        
        Returns:
            A string indicating the game result ("GAME_OVER" or "QUIT")
        """
        self.running = True
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    return "QUIT"
                
                if event.type == pygame.KEYDOWN:
                    # Handle direction changes
                    if event.key == pygame.K_UP:
                        self.snake.change_direction("UP")
                    elif event.key == pygame.K_DOWN:
                        self.snake.change_direction("DOWN")
                    elif event.key == pygame.K_LEFT:
                        self.snake.change_direction("LEFT")
                    elif event.key == pygame.K_RIGHT:
                        self.snake.change_direction("RIGHT")
            
            # Update game state
            self._update()
            
            # Render everything
            self._render()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS
            
        return "GAME_OVER"
    
    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        Moves the snake, checks for collisions, and handles food consumption.
        """
        # Move the snake
        self.snake.move()
        
        # Check for food collision
        if self.collision.check_food_collision(self.snake, self.food):
            self.snake.grow()
            self.food.randomize_position()
            self.score += 1
            
        # Check for boundary collision
        if self.collision.check_boundary_collision(self.snake):
            self.running = False
            return
            
        # Check for self collision
        if self.collision.check_self_collision(self.snake):
            self.running = False
            return
    
    def _render(self) -> None:
        """
        Render the current game state to the screen.
        
        Draws the snake, food, and score.
        """
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.get_all_segments():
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
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()