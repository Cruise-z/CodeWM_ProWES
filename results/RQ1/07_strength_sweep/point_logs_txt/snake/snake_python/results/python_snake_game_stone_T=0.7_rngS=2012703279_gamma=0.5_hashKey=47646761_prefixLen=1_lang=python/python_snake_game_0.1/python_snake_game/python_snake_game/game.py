"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game lifecycle.
    
    This class manages the game state, updates game elements, and
    handles the main game loop.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 segment_size: int = 20) -> None:
        """
        Initialize the Game with specified dimensions and settings.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each snake segment in pixels
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        
        # Calculate grid dimensions based on screen size and segment size
        self.grid_width = screen_width // segment_size
        self.grid_height = screen_height // segment_size
        
        # Initialize game elements
        self.snake = Snake((screen_width // 2, screen_height // 2), segment_size)
        self.food = Food(self.grid_width, self.grid_height, segment_size)
        self.collision = Collision(screen_width, screen_height, segment_size)
        
        # Game state variables
        self.score = 0
        self.game_over = False
        
    def handle_input(self) -> None:
        """
        Handle keyboard input for changing snake direction.
        
        This method processes pygame events to detect arrow key presses
        and changes the snake's direction accordingly.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.game_over = True
            elif event.type == pygame.KEYDOWN:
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
        Update the game state for one frame.
        
        This method handles snake movement, collision detection,
        and food collection logic.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Get snake head position
        head_position = self.snake.get_head_position()
        
        # Check for collisions
        # Boundary collision
        if self.collision.check_boundary_collision(head_position):
            self.game_over = True
            
        # Self collision
        body_positions = self.snake.get_body_positions()
        if self.collision.check_self_collision(head_position, body_positions):
            self.game_over = True
            
        # Food collision
        if self.collision.check_collision(head_position, self.food.get_position()):
            # Grow the snake
            self.snake.grow()
            
            # Increase score
            self.score += 10
            
            # Generate new food
            self.food.randomize_position()
            
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        This method initializes the game window and runs the main
        game loop until the game is over.
        
        Returns:
            A string indicating the game result ("Game Over" or "Quit")
        """
        # Initialize Pygame
        pygame.init()
        
        # Set up the display
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Set up the clock for controlling frame rate
        clock = pygame.time.Clock()
        
        # Main game loop
        running = True
        while running and not self.game_over:
            # Handle input
            self.handle_input()
            
            # Update game state
            self.update()
            
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw snake
            for segment in self.snake.get_all_positions():
                pygame.draw.rect(
                    screen,
                    (0, 255, 0),  # Green color
                    pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
                )
                
            # Draw food
            food_pos = self.food.get_position()
            pygame.draw.rect(
                screen,
                (255, 0, 0),  # Red color
                pygame.Rect(food_pos[0], food_pos[1], self.segment_size, self.segment_size)
            )
            
            # Update display
            pygame.display.flip()
            
            # Control game speed
            clock.tick(10)  # 10 FPS
            
        # Clean up
        pygame.quit()
        
        if self.game_over:
            return "Game Over"
        else:
            return "Quit"