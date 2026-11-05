"""
Test suite for the Flappy Bird game implementation.
Tests cover core game logic including bird physics, pipe movement,
collision detection, scoring, and game state transitions.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird


def test_bird_initialization():
    """Test Bird initialization and basic properties."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    assert bird.x == 100.0
    assert bird.y == 300.0
    assert bird.width == 30
    assert bird.height == 30
    assert bird.alive is True
    assert bird.collided is False
    assert bird.flap_impulse == -8.0


def test_bird_flap():
    """Test Bird flap functionality."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    # Initial velocity should be 0
    assert bird.vy == 0.0
    
    # After flapping, velocity should change
    bird.flap()
    assert bird.vy == -8.0  # flap_impulse value


def test_bird_apply_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    # Apply gravity
    bird.apply_gravity(0.5)
    assert bird.vy == 0.5  # gravity adds to velocity


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    bird.vy = 5.0
    
    # Update position
    bird.update_position()
    assert bird.y == 305.0  # y + vy


def test_bird_bounds():
    """Test Bird boundary calculation."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    left, top, right, bottom = bird.bounds()
    assert left == 100.0
    assert top == 300.0
    assert right == 130.0
    assert bottom == 330.0


def test_bird_reset():
    """Test Bird reset functionality."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    bird.vy = 5.0
    bird.alive = False
    bird.collided = True
    
    bird.reset(x=200.0, y=400.0)
    
    assert bird.x == 200.0
    assert bird.y == 400.0
    assert bird.vy == 0.0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test Pipe initialization and properties."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    assert pipe.x == 300.0
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    # Move pipe left by 3 units
    pipe.move(-3.0)
    assert pipe.x == 297.0


def test_pipe_gap_bounds():
    """Test Pipe gap boundary calculation."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 250.0  # gap_y
    assert gap_bottom == 400.0  # gap_y + gap_size


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    # Test with world height of 600
    upper_rect, lower_rect = pipe.body_regions(600)
    
    # Upper pipe rectangle: (x, 0, x+width, gap_y)
    assert upper_rect == (300.0, 0.0, 360.0, 250.0)
    
    # Lower pipe rectangle: (x, gap_y+gap_size, x+width, world_height)
    assert lower_rect == (300.0, 400.0, 360.0, 600.0)


def test_collision_bird_boundaries():
    """Test collision detection with world boundaries."""
    from flappy_bird_game.collision import bird_hits_boundary
    
    # Test hitting bottom boundary
    bird = Bird(x=100.0, y=600.0, width=30, height=30)  # at bottom edge
    result = bird_hits_boundary(bird, 600)
    assert result is True
    
    # Test hitting top boundary
    bird.y = 0.0
    result = bird_hits_boundary(bird, 600)
    assert result is True
    
    # Test not hitting boundaries
    bird.y = 300.0
    result = bird_hits_boundary(bird, 600)
    assert result is False


def test_collision_bird_pipe_upper():
    """Test collision detection with upper pipe region."""
    from flappy_bird_game.collision import bird_hits_pipe
    
    bird = Bird(x=320.0, y=200.0, width=30, height=30)
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    # Bird should hit upper pipe region
    result = bird_hits_pipe(bird, pipe, 600)
    assert result is True


def test_collision_bird_pipe_lower():
    """Test collision detection with lower pipe region."""
    from flappy_bird_game.collision import bird_hits_pipe
    
    bird = Bird(x=320.0, y=450.0, width=30, height=30)
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    # Bird should hit lower pipe region
    result = bird_hits_pipe(bird, pipe, 600)
    assert result is True


def test_collision_bird_pipe_no_collision():
    """Test no collision when bird passes pipe safely."""
    from flappy_bird_game.collision import bird_hits_pipe
    
    bird = Bird(x=370.0, y=300.0, width=30, height=30)
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    # Bird should not collide with pipe (between gap)
    result = bird_hits_pipe(bird, pipe, 600)
    assert result is False


def test_game_initialization():
    """Test Game initialization and basic properties."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 3.0
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0
    assert game.end_when_no_pipes is False


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(400, 600, 0.5, 3.0)
    
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_without_pipes():
    """Test stepping through game without pipes."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Initial state
    initial_state = game.get_state()
    assert initial_state['state'] == 'running'
    assert initial_state['score'] == 0
    assert initial_state['bird']['x'] == 100.0
    assert initial_state['bird']['y'] == 300.0
    assert initial_state['bird']['vy'] == 0.0
    assert len(initial_state['pipes']) == 0
    
    # Step the game
    game.step()
    
    # State should remain running
    state = game.get_state()
    assert state['state'] == 'running'
    assert state['score'] == 0
    # Bird should have moved due to gravity
    assert state['bird']['y'] > 300.0
    assert len(state['pipes']) == 0


def test_game_flap():
    """Test flap functionality in game."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Initial velocity
    initial_state = game.get_state()
    assert initial_state['bird']['vy'] == 0.0
    
    # Flap
    game.flap()
    
    # Velocity should change
    state = game.get_state()
    assert state['bird']['vy'] == -8.0


def test_game_step_with_collision():
    """Test game step causing collision with ground."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe that doesn't block bird initially, then move it closer
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Step enough times to make bird fall and hit ground
    for _ in range(20):
        game.step()
        state = game.get_state()
        if state['state'] != 'running':
            break
    
    # Game should be over
    final_state = game.get_state()
    assert final_state['state'] == 'game_over'
    assert final_state['bird']['collided'] is True


def test_game_scoring():
    """Test scoring when bird passes pipe."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe at x=300
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Position bird at correct x to trigger scoring
    # Let's simulate bird moving past pipe by manually setting position
    bird = game.bird
    bird.x = 330.0  # Just after pipe edge
    
    # Step to trigger scoring logic
    game.step()
    
    # Score should be 1 now
    assert game.score == 1
    assert pipe.scored is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe and flap
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    game.flap()
    
    # Modify state
    game.score = 5
    game.state = 'game_over'
    
    # Reset
    game.reset()
    
    # All should be reset to initial state
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0
    assert game.bird.x == 100.0
    assert game.bird.y == 300.0
    assert game.bird.vy == 0.0
    assert game.bird.alive is True
    assert game.bird.collided is False


def test_game_completion():
    """Test game completion when no pipes and end_when_no_pipes is True."""
    game = Game(400, 600, 0.5, 3.0)
    game.end_when_no_pipes = True
    
    # Step several times to let bird move and no pipes present
    for _ in range(20):
        game.step()
        state = game.get_state()
        if state['state'] != 'running':
            break
    
    # Game should be completed
    final_state = game.get_state()
    assert final_state['state'] == 'completed'