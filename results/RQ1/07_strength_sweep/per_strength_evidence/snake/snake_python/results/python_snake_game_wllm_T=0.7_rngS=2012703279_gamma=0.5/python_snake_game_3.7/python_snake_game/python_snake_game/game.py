"""
Game orchestration module for the Python Snake Game.

This module handles the main game loop, user input processing,
and coordination between game entities.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Orchestrates the main game logic and flow.
    
    Manages the game state, user input, and interactions between
    the snake, food, and collision detection systems.
    """

    def __init__(self, screen_size: Tuple[int, int] = (800, 600),
                 initial_snake_position: Tuple[int, int] = (100, 100),
                 segment_size: int = 20) -> None:
        """
        Initialize the game with specified parameters.
        
        Args:
            screen_size: Width and height of the game screen
            initial_snake_position: Starting position for the snake
            segment_size: Size of each snake and food segment
        """
        self.screen_size = screen_size
        self.segment_size = segment_size
        
        # Initialize game entities
        self.snake = Snake(initial_position=initial_snake_position,
                          segment_size=segment_size)
        self.food = Food(grid_size=(screen_size[0] // segment_size,
                                   screen_size[1] // segment_size),
                        segment_size=segment_size)
        self.collision = Collision(screen_size=screen_size,
                                  segment_size=segment_size)
        
        # Game state
        self.running = False
        self.score = 0
        
    def handle_input(self) -> None:
        """
        Process user input for controlling the snake.
        
        Handles keyboard events to change snake direction.
        """
        # Get pressed keys
        keys = pygame.key.get_pressed()
        
        # Determine new direction based on key presses
        new_direction = self.snake.direction  # Default to current direction
        
        if keys[pygame.K_UP]:
            new_direction = (0, -1)
        elif keys[pygame.K_DOWN]:
            new_direction = (0, 1)
        elif keys[pygame.K_LEFT]:
            new_direction = (-1, 0)
        elif keys[pygame.K_RIGHT]:
            new_direction = (1, 0)
            
        # Update snake direction if it's a valid change
        self.snake.change_direction(new_direction)
        
    def update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        Handles snake movement, collision detection, and food consumption.
        """
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        head_pos = self.snake.head
        segments = self.snake.segments
        
        # Check wall collision
        if self.collision.check_wall_collision(head_pos):
            self.running = False
            return
            
        # Check self collision
        if self.collision.check_self_collision(head_pos, segments):
            self.running = False
            return
            
        # Check food collision
        if self.collision.check_food_collision(head_pos, self.food.position):
            # Grow snake and increase score
            self.snake.grow()
            self.score += 1
            
            # Generate new food
            self.food.consume()
            self.food.generate_food(segments)
            
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the game result ("win" or "lose")
        """
        # Initialize pygame
        pygame.init()
        
        # Set up the display
        screen = pygame.display.set_mode(self.screen_size)
        pygame.display.set_caption("Python Snake Game")
        
        # Set up clock for consistent frame rate
        clock = pygame.time.Clock()
        
        # Generate initial food
        self.food.generate_food(self.snake.segments)
        
        # Set game state
        self.running = True
        
        # Main game loop
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle input
            self.handle_input()
            
            # Update game state
            self.update_game_state()
            
            # Render game
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw snake
            for segment in self.snake.segments:
                pygame.draw.rect(screen, (0, 255, 0), 
                               pygame.Rect(segment[0], segment[1], 
                                          self.segment_size, self.segment_size))
            
            # Draw food
            pygame.draw.rect(screen, (255, 0, 0), 
                           pygame.Rect(self.food.position[0], self.food.position[1], 
                                      self.segment_size, self.segment_size))
            
            # Update display
            pygame.display.flip()
            
            # Control game speed
            clock.tick(10)  # 10 FPS
            
        # Clean up
        pygame.quit()
        
        # Return game result
        return "lose"  # Game ends when snake dies, so it's a loss