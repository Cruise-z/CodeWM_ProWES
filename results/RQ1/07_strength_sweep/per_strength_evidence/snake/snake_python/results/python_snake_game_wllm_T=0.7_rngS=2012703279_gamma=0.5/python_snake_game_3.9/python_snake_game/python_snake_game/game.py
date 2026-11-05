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
        Initialize the game with default parameters.
        
        Args:
            screen_size: Dimensions of the game screen (width, height)
            initial_snake_position: Starting position of the snake
            segment_size: Size of each snake segment and grid cell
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
        self.score = 0
        self.game_over = False
        
        # Clock for controlling game speed
        self.clock = pygame.time.Clock()
        
        # Game speed (frames per second)
        self.fps = 10
        
    def handle_input(self) -> None:
        """
        Process user input for snake direction changes.
        """
        # Get pressed keys
        keys = pygame.key.get_pressed()
        
        # Change direction based on key presses
        if keys[pygame.K_UP]:
            self.snake.change_direction((0, -1))
        elif keys[pygame.K_DOWN]:
            self.snake.change_direction((0, 1))
        elif keys[pygame.K_LEFT]:
            self.snake.change_direction((-1, 0))
        elif keys[pygame.K_RIGHT]:
            self.snake.change_direction((1, 0))
            
    def update(self) -> None:
        """
        Update game state for one frame.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check collisions
        head_position = self.snake.head
        segments = self.snake.segments
        food_position = self.food.position
        
        # Check if snake ate food
        if self.collision.check_food_collision(head_position, food_position):
            # Grow the snake and increase score
            self.snake.grow()
            self.score += 1
            
            # Generate new food
            self.food.generate_food(segments)
            
        # Check for collisions
        if (self.collision.check_wall_collision(head_position) or
            self.collision.check_snake_collision(head_position, segments)):
            self.game_over = True
            
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the game result ("Game Over" or "Quit")
        """
        # Initialize pygame
        pygame.init()
        
        # Set up the display
        screen = pygame.display.set_mode(self.screen_size)
        pygame.display.set_caption("Python Snake Game")
        
        # Main game loop
        running = True
        while running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                    
            # Handle input
            self.handle_input()
            
            # Update game state
            self.update()
            
            # Draw everything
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
            self.clock.tick(self.fps)
            
            # Check if game is over
            if self.game_over:
                # Display game over message (simplified)
                print(f"Game Over! Final Score: {self.score}")
                running = False
                
        # Clean up
        pygame.quit()
        return "Game Over" if self.game_over else "Quit"
        
    def reset(self) -> None:
        """
        Reset the game to its initial state.
        """
        self.snake.reset()
        self.food.reset()
        self.score = 0
        self.game_over = False