"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game mechanics.
    
    This class manages the game state, handles user input, updates game objects,
    and controls the game loop.
    """
    
    def __init__(self, screen_size: Tuple[int, int] = (800, 600), 
                 segment_size: int = 20) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            screen_size: The dimensions of the game window (width, height)
            segment_size: The size of each grid cell in pixels
        """
        self.screen_size = screen_size
        self.segment_size = segment_size
        
        # Initialize game objects
        self.snake = Snake(
            initial_position=(screen_size[0] // 2, screen_size[1] // 2),
            segment_size=segment_size
        )
        self.food = Food(
            grid_size=screen_size,
            segment_size=segment_size
        )
        self.collision = Collision(
            grid_size=screen_size,
            segment_size=segment_size
        )
        
        # Game state
        self.score = 0
        self.game_over = False
        self.clock = pygame.time.Clock()
        
    def handle_input(self) -> None:
        """
        Handle user input for controlling the snake.
        
        This method processes keyboard events to change the snake's direction.
        """
        keys = pygame.key.get_pressed()
        
        # Define direction mappings
        directions = {
            pygame.K_UP: (0, -1),
            pygame.K_DOWN: (0, 1),
            pygame.K_LEFT: (-1, 0),
            pygame.K_RIGHT: (1, 0)
        }
        
        # Change direction based on pressed keys
        for key, direction in directions.items():
            if keys[key]:
                self.snake.change_direction(direction)
                break
                
    def update(self) -> None:
        """
        Update the game state.
        
        This method handles snake movement, collision detection, and food consumption.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Get updated head position
        head_position = self.snake.get_head_position()
        
        # Check for collisions
        if (self.collision.check_wall_collision(head_position) or
            self.collision.check_self_collision(head_position, self.snake.get_segments())):
            self.game_over = True
            return
            
        # Check for food collision
        if self.collision.check_food_collision(head_position, self.food.get_position()):
            # Grow the snake
            self.snake.grow()
            
            # Increase score
            self.score += 10
            
            # Generate new food
            self.food.generate_food()
            
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        This method initializes the game window and manages the game loop,
        handling events, updating game state, and rendering the display.
        
        Returns:
            A string indicating the game result ("game_over" or "quit")
        """
        # Initialize Pygame
        pygame.init()
        
        # Create the game window
        screen = pygame.display.set_mode(self.screen_size)
        pygame.display.set_caption("Python Snake Game")
        
        # Main game loop
        running = True
        while running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    if event.key == pygame.K_ESCAPE:
                        running = False
                        
            # Handle input
            self.handle_input()
            
            # Update game state
            self.update()
            
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw snake
            for segment in self.snake.get_segments():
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
            self.clock.tick(10)  # 10 FPS
            
        # Clean up
        pygame.quit()
        
        # Return game result
        if self.game_over:
            return "game_over"
        else:
            return "quit"